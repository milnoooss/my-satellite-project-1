//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
}
document.addEventListener('deviceready', onDeviceReady, false);
//------------------------------------------------------------------------
(function ($) {
    $(function () {
        //---------------------------------------------------------------------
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
        //---------------------------------------------------------------------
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
            mux_list_array_new, dmd, mid_freq, sr, dsq_msg, sat_list_array, tp_list_array, k = 0;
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
        var first_load = true;
        var selTP = $("#my_tpselect")[0];
        var scan_mode = 'sat';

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
            set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
            d3_select_val = '';
            if (localStorage['3d_' + hw_id + '_' + set_id]) d3_select_val = localStorage['3d_' + hw_id + '_' + set_id];
            else d3_select_val = undefined;
            if (d3_select_val == 'off' || d3_select_val == undefined) {
                $('#spectrum_only_5').addClass('hide-me');
            }
            else if (d3_select_val == 'on' || d3_select_val == 'auto') {
                $('#spectrum_only_5').removeClass('hide-me');
            }
            // check_sat_list_ls();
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
        //===========================================================================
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
                        //-------------------------------------------------------------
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
                        //---------------------------------------------------------------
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
            var nit_names = [],
                nit_names_2 = {},
                nit_datas = [],
                nit_original_network_id, nit_stream_id;
            setTimeout(function () {
                setEventListner(function (e) {
                    measure = JSON.parse(e.data);
                    // console.log(measure);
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
                                    clear_reducers();
                                    //console.log('event block');
                                }
                                else {
                                    //console.log('event unblock');
                                    //set3dgr(measure.version, measure.alfa, measure.beta, measure.gamma);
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
                                // console.log(measure.nit_data, 'NIT_DONE');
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
                            //    $('#spectrum_only .list-div').eq(0).removeClass('red yellow');
                            //    $('#spectrum_only_6').removeClass('red yellow');
                            snr_minus_lm(measure.snr, measure.lm_snr, dmd);
                            set_cn(measure.snr);
                            set_kachestvo_signala(measure.lm_snr);
                            $('#nit_orbit_position').show();
                            if (measure.nit_data.orbital_position != undefined) $('#nit_orbit_position').text(measure.nit_data.orbital_position);
                            c______ = (measure.carrier_offset / 1000).toFixed(1);
                            set_carrier_offset(c______, dmd);
                            set_lm_db(measure.lm_snr);
                            if (scan_mode == 'tp') $('.button.scan-channel').removeClass('disabled-default').prop('disabled', false).attr('disabled', false);
                        }
                        else {
                            if (scan_mode == 'tp') $('.button.scan-channel').val('false').addClass('disabled-default').prop('disabled', true).attr('disabled', true);
                            else $('.button.scan-channel').removeClass('disabled-default').prop('disabled', false).attr('disabled', false);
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
                    if (measure.tune_mode == 2) {
                        $('.loader-sc-2').width(measure.scan_progress + '%');
                        if (measure.scan_progress >= 100) {
                            if (event_stop_trigger) {
                                event_stop_trigger = false;
                                $('.scan-channel').disable_default(false).trigger('click');
                            }
                        }
                    }
                    if (measure.channel_scan_progress) {
                        // console.log('channel_scan_progress', measure.channel_scan_progress);
                        $('.loader-sc').width(measure.channel_scan_progress + '%');
                        $('.tp-count').text('Frequency: ' + measure.tp_num + '/' + tp.tp_num);
                        let ch = (+measure.tv_num + +measure.radio_num);
                        $('.ch-count').text(ch);
                        $('.tv-count').text(measure.tv_num);
                        $('.radio-count').text(measure.radio_num);
                    }
                    if (measure.full_db_flag == 1) {
                        $('.error-2, .message-2').show();
                    }
                    if (measure.start_err == 1) {
                        $('.error-1, .message-1').show();
                    }
                    if (measure.finished_flag == 1 || measure.stopped_flag == 1 || measure.destroyed_flag == 1) {
                        $('.message-4').hide();
                        $('.message-3').show();
                        if (!channels_is_exists_work) {
                            channels_is_exists_work = true;
                            channels_is_exists();
                        }
                    }
                });
            }, 500);
        }
        var channels_sorted_file;
        //=======================================================
        /*$.ajax({
            url: '/default_conf/satpos_onid_config.json'
            , method: 'get'
            , complete: function (jqXHR) {
                channels_sorted_file = JSON.parse(jqXHR.responseText);

            }
        });*/
        channels_sorted_file = satposonid;
        // console.log(channels_sorted_file);
        //========================================================
        var lines = [];
        var channels_is_exists_work = false;

        function channels_is_exists() {
            sendComandToResiver('returnGroupes', 'get', {}, function (jqXHR) {
                js_ = JSON.parse(jqXHR.responseText);
                // console.log(js_);
                if (dmd == 0) {
                    console.log(selSAT.selectedIndex, SATList);
                    sel_sat_name = SATList.sat_list[selSAT.selectedIndex].sat_name;
                    sel_sat_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                }
                else if (dmd == 1) {
                    console.log(TERList);
                    sel_sat_name = TERList.sat_list[0].sat_name;
                    sel_sat_id = TERList.sat_list[0].sat_id;
                }
                else if (dmd == 2) {
                    console.log(CABList);
                    sel_sat_name = CABList.sat_list[0].sat_name;
                    sel_sat_id = CABList.sat_list[0].sat_id;
                }
                console.log(sel_sat_name, sel_sat_id);
                links = [];
                js_.groupes.forEach(function (el, id) {
                    if (el[0] == sel_sat_name) {
                        // console.log(el);
                        links.push(el);
                    }
                });
                link = '';
                links.forEach(function (el, id) {
                    if (el[1].indexOf(sel_sat_id) > -1) link = el[1];
                });
                if (link != '' && link != undefined) {
                    u_ = url_to_resiver() + "stream/" + link;
                    var oReq = new XMLHttpRequest();
                    oReq.open("GET", u_, true);
                    oReq.responseType = "arraybuffer";
                    oReq.onload = function (oEvent) {
                        var arrayBuffer = oReq.response; // Note: not oReq.responseText
                        if (arrayBuffer) {
                            var groups_displayed_position = {};
                            var decoder = new TextDecoder("windows-1251");
                            text = decoder.decode(new Uint8Array(arrayBuffer));
                            //  console.log(text);
                            lines = text.split(/[\r\n]/);
                            //console.log(lines);
                            dvb_type_id = 0;
                            sat_pos_id = 0;
                            onid_id = 0;
                            sid_id = 0;
                            line_zero = lines[0];
                            keysVals = line_zero.split(/ /);
                            console.log(groups_displayed_position);
                            keysVals.forEach(function (el, id) {
                                // console.log(el);
                                vals = el.split(/[=,]/);
                                // console.log(vals);
                                if (vals) {
                                    key = vals[0];
                                    val = vals[1];
                                    // console.log(key, val);
                                    if (key == 'note') {
                                        val = val.replace(/"/g, '');
                                        //  console.log(val, val.includes("dvb_type"));
                                        if (val.includes("dvb_type") == false) val = val.replace('sat_pos', 'dvb_type/sat_pos');
                                        //  console.log(val);
                                        val_ = val.split('/');
                                        val_.forEach(function (el_, id_) {
                                            //  console.log(el_);
                                            if (el_ == 'dvb_type') dvb_type_id = id_;
                                            if (el_ == 'sat_pos') sat_pos_id = id_;
                                            if (el_ == 'onid') onid_id = id_;
                                            if (el_ == 'sid') sid_id = id_;
                                        });
                                    }
                                }
                            });
                            var groups_infos = {
                                others: {
                                    sort: -1,
                                    lines: []
                                }
                            };
                            var have_groups = false;
                            for (var i in lines) {
                                var line = lines[i];
                                if (/^#EXTINF/.test(line)) {
                                    i_ = parseInt(i);
                                    next_line = lines[(i_ + 1)];
                                    if (!next_line) {
                                        // console.error('error on line', i, (i_ + 1));
                                        continue;
                                    }
                                    //console.log(next_line);
                                    if (next_line.includes("DVB") == false) next_line = next_line.replace('channel', 'channel/DVBS');
                                    next_line_split = next_line.replace(/\/\//, '').split('/');
                                    next_line_dvb_type = next_line_split[dvb_type_id];
                                    next_line_sat_pos = next_line_split[sat_pos_id];
                                    next_line_onid = parseInt(next_line_split[onid_id]);
                                    next_line_sid = parseInt(next_line_split[sid_id]);
                                    channels_sorted_file.dish_list.forEach(function (el, id) {
                                        // console.log(el, id);
                                        for (var n = 0; n < el.onids.length; n++) {
                                            // console.log(el.onids[n], el.sat_pos, next_line_sat_pos, el.onids[n].onid, next_line_onid);
                                            if ((el.dvb_type == "DVBS" && el.dvb_type == next_line_dvb_type && el.sat_pos == next_line_sat_pos && el.onids[n].onid == next_line_onid) || (el.dvb_type == "DVBT" && el.dvb_type == next_line_dvb_type && el.onids[n].onid == next_line_onid)) {
                                                for (key in el.onids[n].groups) {
                                                    // console.log(el.onids[n].groups[key].sids.indexOf(next_line_sid), el.onids[n].groups[key].sids);
                                                    if (el.onids[n].groups[key].sids.indexOf(next_line_sid) > -1) {
                                                        have_groups = true;
                                                    }
                                                }
                                            }
                                        }
                                    });
                                }
                            };
                            console.log('have_groups=', have_groups);
                            //console.log(groups_infos);
                            //console.log(groups_displayed_position);
                            for (var i in lines) {
                                var line = lines[i];
                                if (/^#EXTINF/.test(line)) {
                                    i_ = parseInt(i);
                                    next_line = lines[(i_ + 1)];
                                    if (!next_line) {
                                        // console.error('error on line', i, (i_ + 1));
                                        continue;
                                    }
                                    if (next_line.includes("DVB") == false) next_line = next_line.replace('channel', 'channel/DVBS');
                                    next_line_split = next_line.replace(/\/\//, '').split('/');
                                    next_line_dvb_type = next_line_split[dvb_type_id];
                                    next_line_sat_pos = next_line_split[sat_pos_id];
                                    next_line_onid = parseInt(next_line_split[onid_id]);
                                    next_line_sid = parseInt(next_line_split[sid_id]);
                                    // next_line_dvb_type = 'DVBS';
                                    // next_line_sat_pos = '850e';
                                    // next_line_onid = 1;
                                    // next_line_sid = 110;
                                    //console.log(next_line_split, next_line_dvb_type, next_line_sat_pos, next_line_onid, next_line_sid);
                                    added_group = '';
                                    changed_logo = '';
                                    changed_name = '';
                                    channels_sorted_file.dish_list.forEach(function (el, id) {
                                        // console.log(el, id);
                                        for (var n = 0; n < el.onids.length; n++) {
                                            // console.log(el.onids[n], el.sat_pos, next_line_sat_pos, el.onids[n].onid, next_line_onid);
                                            if ((el.dvb_type == "DVBS" && el.dvb_type == next_line_dvb_type && el.sat_pos == next_line_sat_pos && el.onids[n].onid == next_line_onid) || (el.dvb_type == "DVBT" && el.dvb_type == next_line_dvb_type && el.onids[n].onid == next_line_onid)) {
                                                for (key in el.onids[n].groups) {
                                                    // console.log(el.onids[n].groups[key].sids.indexOf(next_line_sid), el.onids[n].groups[key].sids);
                                                    if (el.onids[n].groups[key].sids.indexOf(next_line_sid) > -1) {
                                                        groups_displayed_position[el.onids[n].groups[key]['group-title']] = key;
                                                        //console.log(groups_displayed_position, key);
                                                        if (groups_infos[el.onids[n].groups[key]['group-title']] == undefined) {
                                                            //console.log(groups_infos);
                                                            groups_infos[el.onids[n].groups[key]['group-title']] = {
                                                                sort: key,
                                                                lines: []
                                                            };
                                                        }
                                                        groups_infos[el.onids[n].groups[key]['group-title']].lines.push(i_);
                                                        groups_infos[el.onids[n].groups[key]['group-title']].lines.push((i_ + 1));
                                                        added_group = 'group-title="' + el.onids[n].groups[key]['group-title'] + '"';
                                                    }
                                                }
                                                for (key in el.onids[n].picons) {
                                                    if (el.onids[n].picons[key].sid == next_line_sid) {
                                                        //  console.log(el.onids[n].picons[key].sid, next_line_sid, el.onids[n].picons[key].file_name, el.onids[n].picons[key].tvg_name);
                                                        changed_logo = 'tvg-logo="' + el.onids[n]['tvg-logo-path'] + '/' + el.onids[n].picons[key].file_name + '"';
                                                        //  console.log(changed_logo);
                                                        if (el.onids[n].picons[key].tvg_name != undefined) {
                                                            changed_name = 'tvg-name="' + el.onids[n].picons[key].tvg_name + '"';
                                                            //   console.log(changed_name);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    });
                                    //lines[i] += added_group;
                                    last_group = '';
                                    keysVals = line.split(/ (?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)/);
                                    //console.log(line);
                                    keysVals.forEach(function (el, id) {
                                        //console.log(el);
                                        vals = el.split(/[=,]/);
                                        //console.log(vals);
                                        if (vals) {
                                            key = vals[0];
                                            val = vals[1];
                                            if (key == 'tvg-logo') {
                                                if (val) val = val.replace(/"/, '');
                                                // if(changed_logo)
                                                //  console.log(key, val, vals, el, changed_logo);
                                                if (changed_logo != '') {
                                                    //    console.log(el[el.length-1],el[el.length-1]==',', lines[i]);
                                                    if (el[el.length - 1] == ',') changed_logo = changed_logo + ',';
                                                    lines[i] = lines[i].replace(el, changed_logo);
                                                }
                                            }
                                            if (key == 'tvg-name') {
                                                if (val) val = val.replace(/"/, '');
                                                //  if(changed_name)
                                                //    console.log(key, val, vals, el, changed_name);
                                                if (changed_name != '') {
                                                    //  console.log(el[el.length-1],el[el.length-1]==',', lines[i]);
                                                    if (el[el.length - 1] == ',') changed_name = changed_name + ',';
                                                    lines[i] = lines[i].replace(el, changed_name);
                                                }
                                            }
                                            if (key == 'group-title') {
                                                //  console.log(key, val, vals, el, added_group);
                                                if (added_group != '') {
                                                    lines[i] = lines[i].replace(el, added_group);
                                                    last_group = el;
                                                }
                                            }
                                        }
                                    });
                                    // console.log(lines[i]);
                                    //console.log('have_groups=', have_groups, "added_group=", added_group);
                                    if (added_group != '' /*&& !have_groups*/ ) {
                                        a_ = lines[i].split(' ');
                                        //   console.log(a_);
                                        a_.splice(1, 0, added_group);
                                        //  console.log(a_);
                                        lines[i] = a_.join(' ');
                                    }
                                    if (added_group == '' && have_groups) {
                                        a_ = lines[i].split(' ');
                                        //console.log(a_);
                                        a_.splice(1, 0, 'group-title="' + resolveMLStringId('js_translate_5') + '"');
                                        //console.log(a_);
                                        lines[i] = a_.join(' ');
                                    }
                                    if (added_group == '' /*&& !have_groups*/ ) {
                                        groups_infos['others'].lines.push(i_);
                                        groups_infos['others'].lines.push((i_ + 1));
                                    }
                                    // console.log(lines[i]);
                                }
                                // lines[i] += "\r\n";
                            }
                            //console.log(groups_infos);
                            lines_new = [];
                            lines_new.push(lines[0]);
                            lines_new.push(lines[1]);
                            k_l = Object.keys(groups_infos).length;
                            if (groups_infos['others'].lines.length > 0) groups_infos['others'].sort = (k_l - 1);
                            //console.log(groups_infos);
                            for (var i = 0; i < k_l; i++) {
                                for (key in groups_infos) {
                                    if (groups_infos[key].sort == i) {
                                        groups_infos[key].lines.forEach(function (el, id) {
                                            lines_new.push(lines[el]);
                                        });
                                    }
                                }
                            }
                            console.log(groups_displayed_position);
                            //  console.log(lines, lines_new);
                            lines = lines_new;
                            //  console.log("lines.length = ", lines.length);
                            //$('.wrapper-group').show();
                            $('#playlist-wrapper').show();
                            //playlist = link.replace(/^\./, '').replace(/_ID_\d+/, '')
                            play_list_show(lines, groups_displayed_position, groups_infos, have_groups);
                            //write_file(playlist);
                        }
                    };
                    oReq.send(null);
                }
            });
        }
        //---------------------playlists show-------------------------------------
        function play_list_show(play_list, channels_groups_positions, groups_infos, have_groups) {
            var groups_channels = [[]];
            var others = [];
            var groups = [resolveMLStringId('js_translate_4')]; //All channels
            $('#playlist-wrapper').children().remove();
            $('#headers').children().remove();
            for (var i in play_list) {
                i_ = parseInt(i);
                i_ += 1;
                next_line = lines[i_];
                var has_group = false,
                    group_id = 0;
                var line = lines[i];
                if (/^#EXTINF/.test(line)) {
                    keysVals = line.split(/ (?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)/);
                    //console.log(keysVals, line);
                    keysVals.forEach(function (el, id) {
                        // console.log(el);
                        vals = el.split(/[=,]/);
                        // console.log(vals);
                        if (vals) {
                            key = vals[0];
                            val = vals[1];
                            if (key == 'group-title') {
                                // console.log(key, val, vals, el, added_group);
                                val = val.replace(/"/g, '');
                                ind_ = groups.indexOf(val);
                                //console.log(val, ind_);
                                if (ind_ == -1) {
                                    group_id = groups.push(val);
                                    group_id = group_id - 1;
                                    has_group = true;
                                }
                                else {
                                    has_group = true;
                                    group_id = ind_;
                                }
                            }
                        }
                    });
                    //console.log(has_group, group_id);
                    if (!has_group) {
                        group_id = 0;
                    }
                    channel_title = line.split(',');
                    channel_title = channel_title[channel_title.length - 1];
                    if (groups_channels[group_id] == undefined) groups_channels[group_id] = [];
                    if (group_id != 0) {
                        groups_channels[0].push({
                            title: channel_title.trim(),
                            url: next_line
                        });
                    }
                    else {
                        others.push({
                            title: channel_title.trim(),
                            url: next_line
                        });
                    }
                    groups_channels[group_id].push({
                        title: channel_title.trim(),
                        url: next_line
                    });
                }
            }
            //------- show categories in plailists------------------------------------
            console.log("groups_channels=", groups_channels, "groups=", groups, "channels_groups_positions=", channels_groups_positions);
            //---------слайдер--------------------------------------------------
            for (key in channels_groups_positions) channels_groups_positions[key] = parseInt(channels_groups_positions[key]) + 1;
            channels_groups_positions[resolveMLStringId('js_translate_4')] = 0; //add "All channels"
            show_arr = [];
            for (key in channels_groups_positions) {
                show_arr[channels_groups_positions[key]] = {
                    k: key,
                    id: groups.indexOf(key)
                };
            }
            //console.log(show_arr);
            div = document.createElement('div');
            $(div).prop('id', 'tabs').attr('id', 'tabs');
            ul = '<ul>';
            for (i in groups) {
                ul += '<li><a href="#tabs-' + i + '">' + groups[i] + '</a></li>';
            }
            ul += '</ul>';
            $(div).append(ul);
            for (i in groups_channels) {
                div_ = document.createElement('div');
                $(div_).prop('id', 'tabs-' + i).attr('id', 'tabs-' + i);
                for (j in groups_channels[i]) {
                    $(div_).append('<div class="channel-line list clearfix" channel-url="' + groups_channels[i][j].url + '">' + '<div class="channel-name">' + groups_channels[i][j].title.replace('*', '') + '</div><div class="channel-is-scrambled">' + (groups_channels[i][j].title.indexOf('*') > -1 ? "$" : "") + '</div></div>');
                }
                $(div).append(div_);
            }
            $('#playlist-wrapper').append(div);
            $('#tabs').tabs();
            //----------save(download) playlist and call iptv player--------------
        }
        $('.scan-channel').on('click touch', function (event) {
            if ($(this).hasClass('disabled-default')) {
                event.preventDefault();
                return false;
            }
            // console.log('is_checked', is_checked, 'is_checked_true', is_checked_true);
            $('.download-wrapper').hide();
            data = {
                sat_id: $('#my_select').val(),
                tp_id: $('#my_tpselect').val(),
                free_only: $('#encoding-type').val(),
                nit: $('#network-search').val(),
                channel_type: $('#channel-type').val(),
                mode: $('#scan-mode').val()
            }
            if (dmd == 1) {
                data.sat_id = 0;
            }
            else if (dmd == 2) {
                data.sat_id = 1;
            }
            sendComandToResiver('scanChannels', 'get', data, function (jqXHR) {
                $('.loader-sc-2, .system-checking, .system-checking-message').hide();
                $('.loader-bg-3, .loader-sc-text').show();
                $('.message-4, .search-end-message, .search-end-message-1, .search-end-message-2').show();
                $('#snr_only_snr, #snr_only_scala, #rowquality').addClass('hide-me');
                $('.loader-sc').width(0);
                $('.tv-count').text(0);
                $('.radio-count').text(0);
                $('.tv-text').text(resolveMLStringId('js_translate_2'));
                $('.radio-text').text(resolveMLStringId('js_translate_3'));
                $('.channels-wrapper').remove();
                $('#nit_orbit_position, #nit_orbit_position_1, #nit_orbit_position_2, #nit_orbit_position_3').text('');
                set_lm_db(0);
                set_carrier_offset(-99999999, dmd);
                set_cn(0);
                signal_line_width(0);
                snr_minus_lm(0, 0);
                // console.log(jqXHR);
            });
            $('#debug-wrapper').addClass('info');
            $('select').disable();
            $('.scan-channel').hide();
            $('#debug').children().addClass('hide-me').eq(0).removeClass('hide-me');
            event.preventDefault();
            return false;
        });
        $('#scan-mode').on('change', function (event) {
            scan_mode = $(this).val();
            if (scan_mode == 'blindscan') {
                $('#network-search').val('false').addClass('disabled-default').prop('disabled', true).attr('disabled', true);
            }
            else {
                $('#network-search').removeClass('disabled-default').prop('disabled', false).attr('disabled', false);
            }
        });
        $('select').on('change', function () {
            remove_disabled();
        });
        burger_menu_open_work(false);
        $(document).on('burger-menu-open', function (event) {
            //tpListSelected();
            sendComandToResiver('commonEvent', 'get', {});
        });
        burger_menu_close_work(false);
        $(document).on('burger-menu-close', function (event) {
            location.reload();
        });
    });
})(jQuery);
