//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
    (function ($) {
        $(function () {
            //------------------------------------------------------------------------
            var suc = function (p) {
                console.log(p.coords.latitude + " " + p.coords.longitude);
                localStorage['latitude'] = p.coords.latitude;
                localStorage['longitude'] = p.coords.longitude;
            };
            var locFail = function () {
                console.log("get geolocation failed")
            };
            var geoOptions = {
                maximumAge: 5 * 60 * 1000,
                timeout: 10000
            };
            if (!localStorage['coord_type']) localStorage['coord_type'] = 'auto';
            if (localStorage['coord_type'] == 'auto') {
                navigator.geolocation.getCurrentPosition(suc, locFail, geoOptions)
            }
            //------------------------------------------------------------------------
            var is_event_start = false;
            var update_3d_lnb_timer = Date.now();
            var update_3d_timeout = 1000;
            var INIT_3D_MAX = 3;
            var init_3d_retry = INIT_3D_MAX;
            var SATList = {},
                TERList = {},
                CABList = {},
                resiverSettings = {};
            var tone = {
                    enabled: 0
                },
                mux_list_array_new, ls_json_last, dmd, mid_freq, sr, dsq_msg, sat_list_array, tp_list_array, k = 0;
            var selSAT = $("#my_select")[0];
            if ($('#finder').hasClass('s')) {
                dmd = 0
            }
            else if ($('#finder').hasClass('t')) {
                dmd = 1
            }
            else if ($('#finder').hasClass('c')) {
                dmd = 2
            }
            var findMode = 'snr';
            var selTP = $("#my_tpselect")[0];
            var first_load = true;
            ///----------------------------------
            var ants = antenna_list;
            if (localStorage['antenns'] == undefined) localStorage['antenns'] = -1
            var i__ = +localStorage['antenns'];
            if (localStorage['antenna_name'] == undefined) localStorage['antenna_name'] = -1
            var i_ = +localStorage['antenna_name'];
            //var ants = JSON.parse(localStorage['added_dish']);
            console.log(ants);

            function setLastTpList() {
                if (!first_load) return;
                first_load = false;
                if (localStorage['my_tpselect'] != undefined && dmd == 0) $("#my_tpselect").val(localStorage['my_tpselect']);
                if (localStorage['my_tpselect_t'] != undefined && dmd == 1) $("#my_tpselect").val(localStorage['my_tpselect_t']);
                if (localStorage['my_tpselect_c'] != undefined && dmd == 2) $("#my_tpselect").val(localStorage['my_tpselect_c']);
                console.log('last tp id=', $("#my_tpselect").val());
            }

            function setSatListLast() {
                if (localStorage['SATList'] != undefined) $('#my_select').val(localStorage['SATList']);
                satListSelected();
            }

            function satListSelected() {
                if (selSAT.selectedIndex == -1) selSAT.selectedIndex = 0;
                // console.log("=" + selSAT.selectedIndex, SATList.sat_list[selSAT.selectedIndex]);
                localStorage['SATList'] = $('#my_select').val();
                d3_select_val = '';
                set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                d3_select_val = get_set_3d_val(set_id);
                if (d3_select_val == 'off' || d3_select_val == undefined) {
                    $('#spectrum_only_5').addClass('hide-me');
                }
                else if (d3_select_val == 'on' || d3_select_val == 'auto') {
                    $('#spectrum_only_5').removeClass('hide-me');
                }
                sendAjaxToResiverCustomUrl(url_to_command('returnTPList') + '&sat_id=' + selSAT.value, 'get', {}, function (jqXHR) {
                    var sel_ = document.getElementById("my_tpselect");
                    sel_.length = 0;
                    tp = JSON.parse(jqXHR.responseText);
                    tp_list_array = tp.tp_list;
                    for (var i = 0; i < tp.tp_num; i++) {
                        option = document.createElement('option');
                        option.value = tp.tp_list[i].id;
                        option.innerHTML = tp.tp_list[i].freq + (tp.tp_list[i].polarity ? " V " : " H ") + tp.tp_list[i].sr;
                        sel_.append(option);
                    }
                    remove_disabled();
                    setLastTpList();
                    console.log(">>>satlist selected");
                    tpListSelected();
                });
            }

            function terListSelected() {
                console.log('TERlist=', TERList);
                set_id = TERList.sat_list[0].sat_id;
                sendAjaxToResiverCustomUrl(url_to_command('returnTPList') + '&sat_id=' + set_id, 'get', {}, function (jqXHR) {
                    var sel_ = document.getElementById("my_tpselect");
                    sel_.length = 0;
                    tp = JSON.parse(jqXHR.responseText);
                    tp_list_array = tp.tp_list;
                    console.log('tp from box=', tp_list_array);
                    console.log("ter_cfg=", ter_cfg);
                    //------------------------------------------
                    ter_cfg.countries.forEach(function (el, id) {
                        if (el.name == resiverSettings.settings.dvbt_info.country) {
                            mux_list_array = ter_cfg.muxes[el.mux_list].tp_list;
                            mux = el.mux_list;
                        }
                    });
                    console.log('country=', resiverSettings.settings.dvbt_info.country, 'mux_list=', mux);
                    console.log('tp from app=', mux_list_array);
                    tp_list_erased = [];
                    tp_list_erased_new1 = [];
                    mux_list_array_old = [];
                    mux_list_array_new = [];
                    tp_other_items = {
                        "polarity": 0,
                        "id": 65535,
                        "sat_id": 0,
                        "pat_version": 0,
                        "scrambled": 0,
                        "tone": 0,
                        "nim_type": 11,
                        "enable_lcn": 0,
                        "emm_num": 0,
                        "emm_list": []
                    };
                    tp_list_array.forEach(function (el, id) {
                        if (el.nim_type != 11) tp_list_erased.push(el);
                    });
                    tp_list_erased_new = tp_list_erased;
                    console.log("tp_list_erased=", tp_list_erased);
                    mux_list_array.forEach(function (el, id) {
                        existed = false
                        tp_list_erased.forEach(function (el_, id_) {
                            if (el_.freq == el.freq && el_.sr == el.sr) {
                                console.log("exist el_=", el_, "el=", el);
                                el_ = {...el_, ...el
                                }
                                console.log("el_=", el_);
                                mux_list_array_old.push(el_);
                                tp_list_erased_new[id_].nim_type = 11;
                                //delete el.key;
                                //el = JSON.parse(JSON.stringify(el));
                                existed = true
                                return
                            }
                        });
                        if (existed == false) mux_list_array_new.push({...el, ...tp_other_items
                        })
                    });
                    console.log("tp_list_erased_new=", tp_list_erased_new);
                    tp_list_erased_new.forEach(function (el, id) {
                        if (el.nim_type != 11) tp_list_erased_new1.push(el);
                    });
                    console.log("tp_list_erased_new1=", tp_list_erased_new1);
                    console.log('mux_list_array_old=', mux_list_array_old);
                    console.log('mux_list_array_new=', mux_list_array_new);
                    mux_list_array_new = tp_list_erased_new1.concat(mux_list_array_old, mux_list_array_new);
                    console.log('mux_list_array_new_final=', mux_list_array_new);
                    //--------------------------------------------------------------
                    console.log(mux_list_array_new);
                    resiverSettings.tp_list = mux_list_array_new;
                    console.log(resiverSettings);
                    resiverSettings__ = {};
                    resiverSettings__.tp_list = {};
                    $.extend(true, resiverSettings__.tp_list, resiverSettings.tp_list);
                    json = object_to_json(resiverSettings__);
                    sendUpdateConfigComandToResiver(json, function (jqXHR, textStatus) {
                        if (textStatus == 'success') {
                            resp = JSON.parse(jqXHR.responseText);
                            if (resp.ret_code == 'NO_ERR') {
                                setBackgroundColorToActive('#3aaa35');
                                setTimeout(function () {
                                    $('.active').removeClass('active');
                                }, 1500);
                            }
                            else {
                                setBackgroundColorToActive('#e30613');
                                setTimeout(function () {
                                    $('.active').removeClass('active');
                                }, 1500);
                            }
                            remove_disabled();
                        }
                        else {
                            // go_to_connect_page();
                        }
                        set_id = TERList.sat_list[0].sat_id;
                        sendAjaxToResiverCustomUrl(url_to_command('returnTPList') + '&sat_id=' + set_id, 'get', {}, function (jqXHR) {
                            tp = JSON.parse(jqXHR.responseText);
                            tp_list_array = tp.tp_list;
                            console.log('tp from box=', tp_list_array);
                            console.log("ter_cfg=", ter_cfg);
                            //----------------------------------------------
                            for (var i = 0; i < tp_list_array.length; i++) {
                                option = document.createElement('option');
                                option.value = tp_list_array[i].id;
                                ch = "";
                                mux_list_array.forEach(function (el, id) {
                                    if (el.freq == tp_list_array[i].freq && el.sr == tp_list_array[i].sr) ch = 'CH' + el.ch + ': ';
                                });
                                option.innerHTML = ch + tp_list_array[i].freq.toString().slice(0, -3) + '.' + tp_list_array[i].freq.toString().slice(-3) + '  (' + tp_list_array[i].sr + ')';
                                sel_.append(option);
                            }
                            remove_disabled();
                            setLastTpList();
                            tpListSelected();
                        });
                    });
                    //---------------------------------------------------------
                })
            }

            function cabListSelected() {
                console.log('CABlist=', CABList);
                set_id = CABList.sat_list[0].sat_id;
                sendAjaxToResiverCustomUrl(url_to_command('returnTPList') + '&sat_id=' + set_id, 'get', {}, function (jqXHR) {
                    //--------------------------------------
                    var sel_ = document.getElementById("my_tpselect");
                    sel_.length = 0;
                    tp = JSON.parse(jqXHR.responseText);
                    tp_list_array = tp.tp_list;
                    console.log('tp from box=', tp_list_array);
                    //------------------------------------------
                    mux_list_array = cab_cfg;
                    console.log('sr=', $('#sr').val());
                    console.log('tp from app=', mux_list_array);
                    tp_list_erased = [];
                    tp_list_erased_new1 = [];
                    mux_list_array_old = [];
                    mux_list_array_new = [];
                    tp_list_array.forEach(function (el, id) {
                        if (el.nim_type == 4) tp_list_erased.push(el);
                    });
                    tp_list_erased_new = tp_list_erased;
                    console.log("tp_list_erased=", tp_list_erased);
                    tp_other_items = {
                        "sr": 6875,
                        "polarity": 0,
                        "id": 65535,
                        "sat_id": 1,
                        "pat_version": 0,
                        "scrambled": 0,
                        "tone": 0,
                        "nim_type": 0,
                        "enable_lcn": 0,
                        "emm_num": 0,
                        "emm_list": []
                    };
                    mux_list_array.forEach(function (el, id) {
                        existed = false
                        tp_list_erased.forEach(function (el_, id_) {
                            if (el_.freq == el.freq) {
                                //console.log("exist el_=", el_, "el=", el);
                                el_ = {...el_, ...el
                                };
                                //console.log("el_=", el_);
                                mux_list_array_old.push(el_);
                                tp_list_erased_new[id_].nim_type = 0;
                                //delete el.key;
                                //el = JSON.parse(JSON.stringify(el));
                                existed = true
                                return
                            }
                        });
                        if (existed == false) mux_list_array_new.push({...el, ...tp_other_items
                        })
                    });
                    console.log("tp_list_erased_new=", tp_list_erased_new);
                    tp_list_erased_new.forEach(function (el, id) {
                        if (el.nim_type == 4) tp_list_erased_new1.push(el);
                    });
                    console.log("tp_list_erased_new1=", tp_list_erased_new1);
                    console.log('mux_list_array_old=', mux_list_array_old);
                    console.log('mux_list_array_new=', mux_list_array_new);
                    mux_list_array_new = tp_list_erased_new1.concat(mux_list_array_old, mux_list_array_new);
                    console.log('mux_list_array_new_final=', mux_list_array_new);
                    //--------------------------------------------------------------
                    console.log(mux_list_array_new);
                    resiverSettings.tp_list = mux_list_array_new;
                    console.log(resiverSettings);
                    resiverSettings__ = {};
                    resiverSettings__.tp_list = {};
                    $.extend(true, resiverSettings__.tp_list, resiverSettings.tp_list);
                    json = object_to_json(resiverSettings__);
                    sendUpdateConfigComandToResiver(json, function (jqXHR, textStatus) {
                        if (textStatus == 'success') {
                            resp = JSON.parse(jqXHR.responseText);
                            if (resp.ret_code == 'NO_ERR') {
                                setBackgroundColorToActive('#3aaa35');
                                setTimeout(function () {
                                    $('.active').removeClass('active');
                                }, 1500);
                            }
                            else {
                                setBackgroundColorToActive('#e30613');
                                setTimeout(function () {
                                    $('.active').removeClass('active');
                                }, 1500);
                            }
                            remove_disabled();
                        }
                        else {
                            // go_to_connect_page();
                        }
                        set_id = CABList.sat_list[0].sat_id;
                        sendAjaxToResiverCustomUrl(url_to_command('returnTPList') + '&sat_id=' + set_id, 'get', {}, function (jqXHR) {
                            tp = JSON.parse(jqXHR.responseText);
                            tp_list_array = tp.tp_list;
                            console.log('tp from box=', tp_list_array);
                            console.log("cab_cfg=", mux_list_array);
                            //----------------------------------------------
                            for (var i = 0; i < tp.tp_num; i++) {
                                option = document.createElement('option');
                                option.value = tp.tp_list[i].id;
                                s = "Auto";
                                if (tp.tp_list[i].nim_type == 4) s = tp.tp_list[i].sr;
                                ch = "";
                                cab_cfg.forEach(function (el, id) {
                                    if (el.freq == tp_list_array[i].freq && el.ch != "") ch = 'CH' + el.ch + ': ';
                                });
                                option.innerHTML = ch + tp.tp_list[i].freq.toString().slice(0, -3) + '.' + tp.tp_list[i].freq.toString().slice(-3) + '  (' + s + ')';
                                sel_.append(option);
                            }
                            remove_disabled();
                            setLastTpList();
                            tpListSelected();
                        });
                    });
                    //---------------------------------------------------------
                })
            }

            function tpListSelected(e) {
                remove_disabled();
                selTP = $("#my_tpselect")[0];
                if (selTP.selectedIndex == -1) selTP.selectedIndex = 0;
                //     if (selTP.length > 0 && selSAT.selectedIndex > -1 && selTP.selectedIndex > -1) {
                if (dmd == 1) {
                    localStorage['my_tpselect_t'] = $("#my_tpselect").val();
                    console.log('my_tpselect_t id=', localStorage['my_tpselect_t']);
                    if (selTP.length > 0) {
                        mid_freq = tp_list_array[selTP.selectedIndex].freq;
                        sr = tp_list_array[selTP.selectedIndex].sr;
                    }
                    cfg_data = '&state=on&mode=snr&freq=' + mid_freq + '&sr=' + sr + '&pol=' + 1 + '&tone=' + 0 + '&smart_lnb_enabled=' + 0 + '&dmd=' + dmd;
                    //vl = TERList.sat_list[0].lnb_power == 0 ? 'auto' : (TERList.sat_list[0].lnb_power == 1 ? '13V' : '18V');
                    //$('#pwr_5v').val(vl);
                    // console.log('pwr_5v,2 val=', vl, 'lnb_power=', TERList.sat_list[0].lnb_power);
                }
                else if (dmd == 2) {
                    localStorage['my_tpselect_c'] = $("#my_tpselect").val();
                    console.log('my_tpselect_c id=', localStorage['my_tpselect_c']);
                    if (selTP.length > 0) {
                        mid_freq = +tp_list_array[selTP.selectedIndex].freq.toString().slice(0, -3);
                        sr = tp_list_array[selTP.selectedIndex].sr;
                        // $('#sr').val(sr);
                        /*
                        qam = tp_list_array[selTP.selectedIndex].pat_version;
                        if (qam == 8) {
                            qam = 256
                        }
                        else if (qam == 7) {
                            qam = 128
                        }
                        else if (qam == 6) {
                            qam = 64
                        }
                        else if (qam == 5) {
                            qam = 32
                        }
                        else if (qam == 4) {
                            qam = 16
                        }
                        else {
                            qam = 0
                        }
                        $('#qam').val(qam);
                        */
                    }
                    cfg_data = '&state=on&mode=snr&freq=' + mid_freq + '&sr=' + sr + '&pol=' + 1 + '&tone=' + 0 + '&smart_lnb_enabled=' + 0 + '&dmd=' + dmd + '&modulation=' + 0;
                }
                else if (dmd == 0) {
                    selSAT = $("#my_select")[0];
                    localStorage['my_tpselect'] = $("#my_tpselect").val();
                    console.log('my_tpselect id=', localStorage['my_tpselect']);
                    if (SATList.sat_list[selSAT.selectedIndex].lnb_type == 2) {
                        ton = 'auto';
                    }
                    else {
                        ton = SATList.sat_list[selSAT.selectedIndex].tone == 0 ? 'off' : 'on';
                    }
                    pow = SATList.sat_list[selSAT.selectedIndex].lnb_power == 0 ? 'auto' : (SATList.sat_list[selSAT.selectedIndex].lnb_power == 1 ? '13V' : '18V');
                    set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                    smart_lnb_enabled_ = get_set_3d_val(set_id) == 'auto' ? 1 : 0;
                    var tone = {
                            enabled: (ton == 'auto' ? '0' : (ton == 'on' ? 1 : 0))
                        },
                        mid_freq, sr, dsq_msg, cmd_4bit;
                    if (selTP.length > 0) {
                        mid_freq = dvbs_calc_mid_freq(tp_list_array[selTP.selectedIndex], sat_list_array[selSAT.selectedIndex], tone);
                        // console.log('mid_freq', mid_freq);
                        sr = tp_list_array[selTP.selectedIndex].sr;
                        if (findMode != 'snr') sr = 63000;
                        /* diseqc */
                        dsq_msg = "";
                        //pow = $('#power').val();
                        pol_ = (pow == 'auto' ? tp_list_array[selTP.selectedIndex].polarity : (pow == '13V' ? '1' : '0'));
                        if (sat_list_array[selSAT.selectedIndex].diseqc10_port > 0) {
                            if (tone.enabled > 0) dsq_msg = "W20,";
                            dsq_msg += "E01038";
                            cmd_4bit = 0xF0 + (sat_list_array[selSAT.selectedIndex].diseqc10_port - 1) * 4 + (1 - pol_) * 2 + tone.enabled;
                            dsq_msg += cmd_4bit.toString(16).toUpperCase();
                        }
                        if (sat_list_array[selSAT.selectedIndex].diseqc11_port > 0 && sat_list_array[selSAT.selectedIndex].diseqc11_port <= 16) {
                            if (dsq_msg != "") {
                                dsq_msg += ",W20,E01039";
                            }
                            else {
                                if (tone.enabled > 0) dsq_msg = "W20,";
                                dsq_msg += "E01039";
                            }
                            cmd_4bit = 0xF0 + (sat_list_array[selSAT.selectedIndex].diseqc11_port - 1);
                            dsq_msg += cmd_4bit.toString(16).toUpperCase();
                            /* example: (35).toString(16,2).padStart(2, "0 ").toUpperCase()) */
                        }
                        if (dsq_msg != "") {
                            if (tone.enabled > 0) dsq_msg += ",W20";
                        }
                        fft_text = '';
                    }
                    cfg_data = '&state=on&mode=snr&freq=' + mid_freq + '&sr=' + sr + '&pol=' + pol_ + '&tone=' + tone.enabled + '&smart_lnb_enabled=' + smart_lnb_enabled_ + '&dmd=' + dmd + '&diseqc_hex=' + dsq_msg;
                }
                set_lm_db(0);
                set_carrier_offset(-99999999, dmd);
                set_cn(0);
                snr_minus_lm(0, 0);
                sendAjaxToResiverCustomUrl(url_to_command('initSmartSNR') + cfg_data, 'get', {}, function (jqXHR) {
                    setTimeout(function () {
                        console.log('is_event_start=', is_event_start);
                        start_my_event_for_n();
                    }, 100);
                });
            }
            //-----------------------------------------------------------------------
            function setEvent_CFG() {
                var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                    sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                        resiverSettings_ = JSON.parse(jqXHR.responseText);
                        $.extend(true, resiverSettings, resiverSettings_);
                        // console.log(resiverSettings);
                        if (dmd == 1) {
                            resiverSettings.settings.dvbt_info.countries.forEach(function (el, id) {
                                if (el.name == resiverSettings.settings.dvbt_info.country) country_id = el.id
                            });
                            console.log(resiverSettings.settings.dvbt_info.country, country_id);
                        }
                        if (dmd == 0) {
                            $('#frequency').children().remove();
                            resiverSettings.settings.lnb_list.forEach(function (el, id) {
                                var val = el.lnb_low_freq + '/' + el.lnb_high_freq;
                                $('#frequency').append('<option value="' + val + '">' + val + '</option>');
                            });
                        }
                        sendComandToResiver('returnSATList', 'get', {}, function (jqXHR) {
                            returnSATList = JSON.parse(jqXHR.responseText);
                            satellites = [];
                            terrestrial = [];
                            cable = [];
                            if (dmd == 0) {
                                returnSATList.sat_list.forEach(function (item, index) {
                                    if (item.sat_mode == 0) satellites.push(item);
                                });
                                returnSATList.sat_list = satellites;
                                returnSATList.sat_num = satellites.length;
                                console.log(returnSATList);
                                $.extend(true, SATList, returnSATList);
                                var sel = $("#my_select");
                                var option;
                                sat_list_array = SATList.sat_list;
                                for (var i = 0; i < SATList.sat_num; i++) {
                                    option = document.createElement('option');
                                    option.value = SATList.sat_list[i].sat_id;
                                    option.innerHTML = SATList.sat_list[i].sat_degree.padStart(5, "") + SATList.sat_list[i].direction + ' ' + SATList.sat_list[i].sat_name;
                                    sel.append(option);
                                }
                            }
                            else if (dmd == 1) {
                                returnSATList.sat_list.forEach(function (item, index) {
                                    if (item.sat_mode == 1) terrestrial.push(item);
                                });
                                returnSATList.sat_list = terrestrial;
                                returnSATList.sat_num = terrestrial.length;
                                console.log(returnSATList);
                                $.extend(true, TERList, returnSATList);
                            }
                            else if (dmd == 2) {
                                returnSATList.sat_list.forEach(function (item, index) {
                                    if (item.sat_mode == 2) cable.push(item);
                                });
                                returnSATList.sat_list = cable;
                                returnSATList.sat_num = cable.length;
                                console.log(returnSATList);
                                $.extend(true, CABList, returnSATList);
                            }
                            //------------------------------------------------------
                            if (dmd == 0) {
                                setSatListLast();
                                sel.on('change', function (event) {
                                    //    console.log("change sat->tp list selected");
                                    update_3d_lnb_timer = Date.now();
                                    update_3d_timeout = 1600;
                                    init_3d_retry = INIT_3D_MAX;
                                    satListSelected();
                                });
                            }
                            else if (dmd == 1) {
                                terListSelected();
                            }
                            else if (dmd == 2) {
                                cabListSelected();
                            }
                            //---------------------------------------------------------
                            $('#my_tpselect').on('change', function (event) {
                                //   console.log("change tp list selected");
                                update_3d_lnb_timer = Date.now();
                                update_3d_timeout = 1600;
                                init_3d_retry = INIT_3D_MAX;
                                tpListSelected();
                            });
                        });
                    });
                });
            }
            window.setEvent_CFG = setEvent_CFG;

            function start_my_event_for_n() {
                if (is_event_start) return;
                is_event_start = true;
                var snr_plus, lm_snr_plus;
                var nit_names = [],
                    nit_names_2 = {},
                    nit_datas = [],
                    nit_original_network_id, nit_stream_id;
                setTimeout(function () {
                    setEventListner(function (e) {
                        measure = JSON.parse(e.data);
                        var callibration_array = [6.7, 6.4, 6.2, 6.0, 5.6, 5.4, 5.2, 5.1, 4.9, 4.4, 4.4, 4.0, 3.9, 3.8, 3.5, 3.4, 3.4, 3.2, 3.0, 3.0, 2.7, 2.7, 2.6, 2.4, 2.5, 2.2, 2.2, 2.1, 2.0, 2.0, 1.9, 2.0, 1.9, 1.7, 1.7, 1.6, 1.6, 1.7, 1.7, 1.7, 1.6, 1.4, 1.3, 1.3, 1.5, 1.4, 1.4, 1.5, 1.3, 1.2, 1.4, 1.4, 1.4, 1.3, 1.2, 1.2, 1.5, 1.4, 1.4, 1.2, 1.2, 1.1, 1.2, 1.1, 1.2, 1.0, 1.2, 0.9, 1.2, 1.0, 1.0, 0.9, 1.2, 1.0, 0.9, 1.1, 1.0, 1.0, 1.0, 0.9, 0.8, 1.1, 0.8, 0.8, 0.8, 0.9, 0.6, 0.7, 0.7, 0.6, 0.5, 0.6, 0.5, 0.7, 0.4, 0.6, 0.4, 0.6, 0.5, 0.4, 0.5, 0.4, 0.4, 0.5, 0.4, 0.3, 0.3, 0.2, 0.3, 0.2, 0.0, 0.4, 0.2, 0.3, 0.2, 0.3, 0.2, 0.4, 0.3, 0.2, 0.3, 0.4, 0.2, 0.3, 0.3, 0.3, 0.1, 0.2, 0.2, 0.2, 0.2, 0.3, 0.2, 0.1, 0.1, 0.2, 0.2, 0.2, 0.2, 0.3, 0.1, 0.1, 0.2, 0.3, 0.2, 0.2, 0.3, 0.4, 0.3, 0.3, 0.2, 0.5, 0.4, 0.4, 0.4, 0.3, 0.4, 0.3, 0.3, 0.5, 0.4, 0.6, 0.6, 0.4, 0.4, 0.3, 0.3, 0.3, 0.4, 0.4, 0.2, 0.4, 0.3, 0.4, 0.4, 0.5, 0.3, 0.4, 0.4, 0.3, 0.4, 0.5, 0.3, 0.6, 0.5, 0.5, 0.3, 0.4, 0.3, 0.4, 0.3, 0.3, 0.3, 0.3, 0.4, 0.3, 0.3, 0.4, 0.5, 0.3, 0.3, 0.3, 0.3, 0.4, 0.2, 0.2, 0.2, 0.2, 0.4, 0.3, 0.3, 0.2, 0.3, 0.2, 0.2, 0.2, 0.2, 0.1, 0.2, 0.3, 0.2, 0.1, 0.3, 0.3, 0.2, 0.1, 0.2, 0.1, 0.0, 0.1, 0.1, 0.0, 0.1, 0.1, 0.2, 0.2, 0.2, 0.1, 0.1, 0.2, 0.2, 0.2, 0.3, 0.1, 0.1, 0.2, 0.1, 0.2, 0.3, 0.1, 0.2, 0.2, 0.0, 0.3, 0.2, 0.2, 0.2, 0.1, 0.2, 0.3, 0.1, 0.2, 0.2, 0.2, 0.2, 0.3, 0.2, 0.1, 0.2, 0.3, 0.2, 0.2, 0.3, 0.0, 0.2, 0.3, 0.3, 0.3, 0.3, 0.2, 0.2, 0.2, 0.2, 0.3, 0.5, 0.3, 0.2, 0.3, 0.0, 0.4, 0.4, 0.4, 0.4, 0.3, 0.4, 0.4, 0.3, 0.3, 0.3, 0.3, 0.4, 0.3, 0.5, 0.2, 0.4, 0.3, 0.3, 0.3, 0.4, 0.5, 0.3, 0.3, 0.5, 0.3, 0.3, 0.3, 0.2, 0.5, 0.3, 0.3, 0.3, 0.2, 0.2, 0.2, 0.2, 0.2, 0.3, 0.4, 0.3, 0.2, 0.3, 0.2, 0.3, 0.0, 0.3, 0.2, 0.3, 0.2, 0.3, 0.2, 0.2, 0.3, 0.1, 0.2, 0.1, 0.2, 0.1, 0.1, 0.2, 0.1, 0.2, 0.3, 0.2, 0.3, 0.1, 0.3, 0.3, 0.3, 0.2, 0.3, 0.3, 0.2, 0.1, 0.1, 0.2, 0.5, 0.3, 0.2, 0.3, 0.2, 0.5, 0.4, 0.5, 0.3, 0.4, 0.3, 0.3, 0.6, 0.5, 0.5, 0.5, 0.6, 0.5, 0.4, 0.5, 0.5, 0.6, 0.6, 0.7, 0.7, 0.8, 0.8, 0.7, 0.7, 0.8, 0.8, 1.0, 0.8, 0.9, 0.9, 0.8, 1.0, 0.8, 1.0, 1.1, 0.8, 1.0, 1.2, 1.1, 0.9, 1.2, 1.2, 1.1, 1.2, 1.2, 1.2, 1.3, 1.2, 1.4, 1.3, 1.3, 1.3, 1.3, 1.5, 1.5, 1.3, 1.4, 1.3, 1.5, 1.4, 1.6, 1.5, 1.5, 1.6, 1.8, 1.5, 1.5, 1.8, 1.7, 1.8, 1.8, 1.8, 1.8, 1.7, 1.8, 2.0, 2.1, 2.0, 2.1, 2.0, 2.2, 2.3, 2.4, 2.5, 2.4, 2.5, 2.6, 2.9, 2.9, 3.2, 3.3, 3.5, 3.6, 3.5, 3.7, 3.9, 4.3, 4.5, 4.5, 4.7, 5.1, 5.1, 5.4, 5.5, 5.8, 6.2, 6.5, 6.5, 6.8, 6.8];
                        d3_select_val = '';
                        if (dmd == 0) {
                            set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                        }
                        else if (dmd == 1) {
                            set_id = TERList.sat_list[0].sat_id;
                        }
                        else if (dmd == 2) {
                            set_id = CABList.sat_list[0].sat_id;
                        }
                        d3_select_val = get_set_3d_val(set_id);
                        if ((((115 - +measure.lpg / 100).toFixed(0) < 30) && d3_select_val == 'auto')) {
                            init_3d_retry = INIT_3D_MAX;
                        }
                        else if ((((115 - +measure.lpg / 100).toFixed(0) >= 30) && (measure.alfa == 360.0 || parseInt(measure.version) !== 101)) && d3_select_val == 'auto') {
                            dtt = Date.now() - update_3d_lnb_timer;
                            if (dtt >= update_3d_timeout && init_3d_retry > 0) {
                                if (--init_3d_retry == 0) {}
                                console.log(">>>start evnt   dtt >= update_3d_timeout && init_3d_retry > 0");
                                tpListSelected();
                                update_3d_lnb_timer = Date.now();
                                if (measure.alfa == 360.0 && parseInt(measure.version) !== 101) {
                                    update_3d_timeout = 1600;
                                }
                                else {
                                    update_3d_timeout = 2000;
                                }
                            }
                        }
                        else if (d3_select_val == 'off' || d3_select_val == undefined) {}
                        else if (d3_select_val == 'on' || d3_select_val == 'auto') {
                            init_3d_retry = INIT_3D_MAX;
                            if (measure.version != undefined) {
                                if (measure.alfa != undefined && measure.beta != undefined && measure.gamma != undefined) {
                                    if (measure.alfa == 360.0 || measure.beta == 360.0 || measure.gamma == 360.0 || measure.version == '0000' || measure.version == 0) {
                                        //console.log('event block');
                                        clear_reducers();
                                        //set_last_alfa_beta_gamma(measure.alfa, measure.beta, measure.gamma);
                                    }
                                    else {
                                        //console.log('event unblock');
                                        set_last_alfa_beta_gamma(measure.alfa, measure.beta, measure.gamma);
                                    }
                                }
                            }
                        }
                        var sel_1 = document.getElementById("my_tpselect");
                        if (dmd == 0) {
                            set_voltage_and_current(measure.lnb_current, measure.lnb_voltage, pol_, dmd);
                            set_3d_protocol(measure.version);
                        }
                        set_rssi(measure.lpg, dmd);
                        if (measure.tune_mode == 0) {
                            set_lm_db(measure.lm_snr);
                            set_cn(measure.snr);
                            if (measure.scan_status == "SCAN_WAITING_LOCK") {
                                clear_kachestvo_signala();
                                snr_minus_lm(0, 0);
                                $('.channel_provider, .channel-line, .channels-wrapper').remove();
                                $('#nit_orbit_position, #nit_orbit_position_1, #nit_orbit_position_2, #nit_orbit_position_3').text('');
                                set_cn(0);
                                set_lm_db(0);
                                set_carrier_offset(-99999999, dmd);
                            }
                            else {
                                if (measure.service_data.scan_status == "SCAN_DONE") {
                                    show_channels(measure);
                                    nit_original_network_id = measure.service_data.original_network_id;
                                    nit_stream_id = measure.service_data.stream_id;
                                    nit_datas = [];
                                    nit_names = [];
                                    nit_names_2 = {};
                                }
                                if (measure.nit_data.scan_status == "NIT_DONE") {
                                    si = measure.nit_data.section_number;
                                    if (measure.nit_data.section_number == 0) {
                                        nit_datas = [];
                                        nit_names = [];
                                        nit_names_2 = {};
                                    }
                                    if (nit_names[si] == undefined) {
                                        nit_datas[si] = measure.nit_data;
                                        nit_names[si] = measure.nit_data.nit_name;
                                    }
                                    else if (nit_names[si] == '' && measure.nit_data.nit_name != '') {
                                        nit_names[si] = measure.nit_data.nit_name;
                                    }
                                    if (nit_names_2[measure.nit_data.network_id] == undefined) {
                                        nit_names_2[measure.nit_data.network_id] = measure.nit_data.nit_name;
                                    }
                                    else if (nit_names[measure.nit_data.network_id] == '' && measure.nit_data.nit_name != '') {
                                        nit_names_2[measure.nit_data.network_id] = measure.nit_data.nit_name;
                                    }
                                    var t__ = false;
                                    nit_datas.forEach(function (el, id) {
                                        if (t__) return;
                                        if (nit_original_network_id == el.network_id) {
                                            el.tp_list.forEach(function (el1, id1) {
                                                if (el1.stream_id == nit_stream_id) {
                                                    t_ = el1.freq / 100 + " " + get_polar_name([el1.polarization]) + " " + el1.symbol_rate / 10 + " " + get_fec_name(el1.fec_inner) + " " + get_mod_name(el1.modulation_type) + " " + get_sys_name(el1.modulation_system);
                                                    $('#nit_orbit_position_1').text(t_);
                                                    t_ = "" + el1.orbital_position / 10 + el1.west_east_flag;
                                                    $('#nit_orbit_position_2').text(t_);
                                                    $('#nit_orbit_position_3').text(nit_names_2[nit_original_network_id]);
                                                    t__ = true;
                                                    return;
                                                }
                                            });
                                        }
                                    });
                                    if (measure.nit_data.section_number == measure.nit_data.last_section_number) {}
                                }
                            }
                            if (measure.lock == 1) {
                                $('#spectrum_only .list-div').eq(0).removeClass('red yellow');
                                $('#spectrum_only_6').removeClass('red yellow');
                                snr_minus_lm(measure.snr, measure.lm_snr, dmd);
                                set_cn(measure.snr);
                                set_kachestvo_signala(measure.lm_snr);
                                $('#nit_orbit_position').show();
                                if (measure.nit_data.orbital_position != undefined) $('#nit_orbit_position').text(measure.nit_data.orbital_position);
                                c______ = (measure.carrier_offset / 1000).toFixed(1);
                                set_carrier_offset(c______, dmd);
                                set_lm_db(measure.lm_snr);
                            }
                            else {
                                $('.channels-wrapper').remove();
                                $('#nit_orbit_position, #nit_orbit_position_1, #nit_orbit_position_2, #nit_orbit_position_3').text('');
                                set_lm_db(0);
                                set_carrier_offset(-99999999, dmd);
                                set_cn(0);
                                signal_line_width(0);
                                snr_minus_lm(0, 0);
                                nit_datas = [];
                                nit_names = [];
                                nit_names_2 = {};
                            }
                        }
                        if (measure.tune_mode == 4 && measure.tp_num > 0) {
                            // console.log(measure);
                        }
                        if (measure.tune_mode == 2) {
                            if (measure.scan_progress < 50) {
                                if (dmd != 0) $('.loader-sc').width(2 * +measure.scan_progress + '%');
                                if (dmd == 0) $('.loader-sc').width(measure.scan_progress + '%');
                                check_ls_started = false;
                                $('.part2').hide();
                                $('.part1').show();
                            }
                            else if ((measure.scan_progress < 100) && (measure.scan_progress >= 50)) {
                                $('.loader-sc').width(measure.scan_progress + '%');
                                check_ls_started = false;
                                $('.part2').show();
                                $('.part1').hide();
                            }
                            else if (measure.scan_progress >= 100) {
                                $('.loader-sc').width('100%');
                                $('input, select, button').disable(false);
                                $('button').disable(false);
                                $('.loader-bg, .part2, .part1').hide();
                                $('.ok-message').show();
                                check_ls();
                            }
                        }
                    });
                }, 500);
            }
            $('#file_type').on('change', function (event) {
                remove_disabled();
            });
            var check_ls_started = false;

            function check_ls() {
                if (check_ls_started) return false;
                check_ls_started = true;
                sendAjaxToResiverCustomUrl(url_to_resiver() + 'mnt/flash/e/ls.json', 'get', {}, function (jqXHR) {
                    ls_json = JSON.parse(jqXHR.responseText);
                    // console.log(ls_json);
                    //sat_l = $("#my_select")[0];
                    //sel_sat_name = $('#my_select option').eq(sat_l.selectedIndex).text();
                    if (dmd == 0) {
                        console.log(selSAT.selectedIndex, SATList);
                        sel_sat_name = SATList.sat_list[selSAT.selectedIndex].sat_name;
                        //sel_sat_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                    }
                    else if (dmd == 1) {
                        console.log(TERList);
                        sel_sat_name = TERList.sat_list[0].sat_name;
                        //sel_sat_id = TERList.sat_list[0].sat_id;
                    }
                    else if (dmd == 2) {
                        console.log(CABList);
                        sel_sat_name = CABList.sat_list[0].sat_name;
                        //sel_sat_id = CABList.sat_list[0].sat_id;
                    }
                    console.log(sel_sat_name);
                    var a_ = [];
                    var a__ = [];
                    ls_json.dir_list.forEach(function (el, id) {
                        // console.log(
                        //
                        //   ls_json_last.dir_list.findIndex(function(el_, ind_){
                        //     return el_.name==el.name;
                        //   }, el)
                        //
                        // );
                        if (ls_json_last.dir_list.findIndex(function (el_, ind_) {
                                return el_.name == el.name;
                            }, el) == -1) {
                            a_.push(ls_json.partition + ':/' + el.name.replace(/\.bin$/, '.json'));
                            a__.push(new_report_name(el.name));
                        }
                    });
                    // console.log(a_, a__);
                    filePath = a_[0];
                    set_report_name(a__[0]);
                    sendComandToResiver('returnReport&report_name=' + filePath, 'get', {}, function (jqXHR) {
                        report_json = JSON.parse(jqXHR.responseText);
                        // console.log(report_json);
                        createReportStructure(report_json);
                    });
                });
            }

            function create_tabele_one(report_json) {
                function t_c_r(text1, text2) {
                    tr1 = document.createElement('tr');
                    tr1_td1 = document.createElement('td');
                    $(tr1_td1).text(text1);
                    tr1_td2 = document.createElement('td');
                    $(tr1_td2).text(text2);
                    $(tr1).append(tr1_td1).append(tr1_td2);
                    return tr1;
                }
                table = document.createElement('table');
                $(table).append(t_c_r('Date', report_json.date)).append(t_c_r('Software', report_json.version.report.software)).append(t_c_r('Serial', report_json.version.report.serial)).append(t_c_r('Satellite', report_json.sat_position + '' + report_json.sat_name)).append(t_c_r('TP number', report_json.tp_num));
                // console.log(table);
                div = document.createElement('div');
                $(div).addClass('table-responsive');
                $(div).append(table);
                return div;
            }

            function create_table_2(report_json) {
                function f_c_r(texts, is_header, class_list) {
                    if (is_header == undefined) is_header = false;
                    tr = document.createElement('tr');
                    if (class_list != undefined) $(tr).addClass(class_list);
                    texts.forEach(function (el, id) {
                        if (is_header) td = document.createElement('th');
                        else td = document.createElement('td');
                        $(td).text(el);
                        $(tr).append(td);
                    });
                    return tr;
                }

                function f_c_r_t(text1, el, table_) {
                    $(table_).append(f_c_r([
            '',
            '',
            '',
            '',
            '',
          ], false, 'empty-line')).append(f_c_r([
            text1,
            'Average',
            el[0].average,
            '',
            'used ' + el[0].tp_used + '/' + report_json.tp_num + ' transponders',
          ])).append(f_c_r([
            '',
            'Minimal',
            el[1].min,
            el[1].tp_idx,
            el[1].freq + ' ' + el[1].polarity + ' ' + el[1].sr + ' ' + el[1].nim_type,
          ])).append(f_c_r([
            '',
            'Maximal',
            el[2].max,
            el[2].tp_idx,
            el[2].freq + ' ' + el[2].polarity + ' ' + el[2].sr + ' ' + el[2].nim_type,
          ])).append(f_c_r([
            '',
            'Divergence',
            el[3].divergence,
            '',
            '',
          ]))
                }
                table = document.createElement('table');
                $(table).append(f_c_r([
          'Parameter',
          '',
          'Value',
          'N',
          'Transponder',
        ], true)).append(f_c_r([
          'Power, W',
          'Horizontal avg.',
          report_json.stats[0].avr_h_pwr,
          '',
          'used ' + report_json.stats[0].h_tp_num + '/' + report_json.tp_num + ' transponders',
        ])).append(f_c_r([
          '',
          'Vertical avg.',
          report_json.stats[1].v_tp_num,
          '',
          'used ' + report_json.stats[1].v_tp_num + '/' + report_json.tp_num + ' transponders',
        ]));
                f_c_r_t('RSSI, dB', report_json.stats[2].rssi_db, table);
                f_c_r_t('C/N, dB', report_json.stats[3].cn_db, table);
                f_c_r_t('LM c/n, dB', report_json.stats[4].lm_cn_db, table);
                div = document.createElement('div');
                $(div).addClass('table-responsive');
                $(div).append(table);
                return div;
            }

            function create_table_3(report_json) {
                function f_c_r(texts, is_header, class_list) {
                    if (is_header == undefined) is_header = false;
                    tr = document.createElement('tr');
                    if (class_list != undefined) $(tr).addClass(class_list);
                    texts.forEach(function (el, id) {
                        if (is_header) td = document.createElement('th');
                        else td = document.createElement('td');
                        $(td).text(el);
                        $(tr).append(td);
                    });
                    return tr;
                }

                function f_c_r_t(el, table_) {
                    $(table_).append(f_c_r([
          el.idx,
          el.freq + ' ' + el.polarity + ' ' + el.sr + '',
          el.rssi,
          el.cnr,
          el.lm_cnr,
          el.per,
          el.result
        ]));
                }
                table = document.createElement('table');
                $(table).append(f_c_r([
          '',
          'Transponder',
          'RSSI, dBuV',
          'C/N, dB',
          'LM, dB',
          'PE',
          'Result'
        ], true));
                report_json.common_param.forEach(function (el, id) {
                    f_c_r_t(el, table);
                });
                div = document.createElement('div');
                $(div).addClass('table-responsive');
                $(div).append(table);
                return div;
            }

            function report_json_to_char_bar(report_json) {
                report_json.common_param.sort(function (a, b) {
                    if (a.freq < b.freq) {
                        return -1;
                    }
                    if (a.freq > b.freq) {
                        return 1;
                    }
                    return 0;
                });
                lables = [];
                data = [];
                backgroundColor = [];
                borderColor = [];
                indx_ = $('#char_arr_type').val();
                report_json.common_param.forEach(function (el, id) {
                    lables.push(el.freq);
                    data.push(el[indx_]);
                    backgroundColor.push('rgba: 0 0 0 1');
                    borderColor.push('rgba: 0 0 0 1');
                });
                create_char_bar(lables, data, backgroundColor, borderColor);
            }

            function create_select_and_char_bars(report_json_) {
                div = document.createElement('div');
                select = document.createElement('select');
                a = {
                    rssi: 'RSSI, dBuV',
                    cnr: 'C/N, dB',
                    lm_cnr: 'LM, dB',
                    per: 'PE'
                };
                for (key in a) {
                    $(select).append('<option value="' + key + '">' + [key] + '</option>');
                }
                $(select).prop('id', 'char_arr_type').attr('id', 'char_arr_type');
                $(select).on('change', function (event) {
                    report_json_to_char_bar(report_json_);
                    remove_disabled();
                    event.preventDefault();
                    return false;
                });
                $(select).val('rssi');
                $(select).trigger('change');
                $(div).append(select);
                return div;
            }

            function create_table_from_report_json(report_json) {}

            function onCreateReportFunction(event) {
                $('input, select, button').disable();
                clear_reducers();
                sendAjaxToResiverCustomUrl(url_to_resiver() + 'mnt/flash/e/ls.json', 'get', {}, function (jqXHR) {
                    ls_json_last = JSON.parse(jqXHR.responseText);
                    // console.log(ls_json);
                });
                setTimeout(function () {
                    // check_ls();
                    // return;
                    $('#debug-wrapper').addClass('info');
                    $('.button.create-report').hide();
                    $('.loader-sc').width(0);
                    $('.loader-bg, .part1').show();
                    $('.ok-message, .part2').hide();
                    $('#debug').children().addClass('hide-me').eq(0).removeClass('hide-me');
                    $('#snr_only_snr, #snr_only_scala, #rowquality').addClass('hide-me');
                    $('#nit_orbit_position').parent().addClass('hide-me');
                    if (dmd == 0) set_i = SATList.sat_list[selSAT.selectedIndex].sat_id;
                    if (dmd == 1) set_i = TERList.sat_list[0].sat_id;
                    if (dmd == 2) set_i = CABList.sat_list[0].sat_id;
                    data = {
                        sat_id: set_i,
                        user_longtitude: localStorage['longitude'],
                        user_altitude: localStorage['latitude'],
                        file_type: $('#file_type').val(),
                    };
                    if (d3_select_val == 'auto' && dmd == 0) {
                        set_i = SATList.sat_list[selSAT.selectedIndex].sat_id
                        d3_select_val = get_set_3d_val(set_i);
                        data = {
                            sat_id: $('#my_select').val(),
                            user_longtitude: localStorage['longitude'],
                            user_altitude: localStorage['latitude'],
                            lnb_3d_serial: localStorage['lnb_3d_calibration'],
                            lnb_alfa: return_lnb_alfa(),
                            lnb_beta: return_lnb_beta(),
                            lnb_gamma: return_lnb_gamma(),
                            lnb_alfa_correction: localStorage['alfa_correction'],
                            lnb_beta_correction: localStorage['beta_correction'],
                            lnb_gamma_correction: localStorage['gamma_correction'],
                            lnb_alfa_ripples: return_lnb_alfa_ripples(),
                            lnb_beta_ripples: return_lnb_beta_ripples(),
                            lnb_gamma_ripples: return_lnb_gamma_ripples(),
                            vendor: return_antenn_manufacturer(),
                            model: return_antenn_model(),
                            diameter: return_antenn_diametr(),
                            offset: return_antenn_offset(),
                            offset_type: return_antenn_offset_type(),
                            file_type: $('#file_type').val(),
                        };
                    }
                    sendComandToResiver('createReport', 'get', data, function (jqXHR) {
                        // console.log(jqXHR)
                    });
                }, 5000);
            }
            $('.create-report').on('click touch', onCreateReportFunction);
        });
    })(jQuery);
}
document.addEventListener('deviceready', onDeviceReady, false);
