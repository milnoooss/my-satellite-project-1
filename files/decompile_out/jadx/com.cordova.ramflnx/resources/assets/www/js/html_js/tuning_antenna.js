//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
}
document.addEventListener('deviceready', onDeviceReady, false);
//------------------------------------------------------------------------
window.system = {
    schema: {
        'gmt': {
            type: 'string',
            json_path: 'system.time.gmt'
        },
        'timezone': {
            type: 'string',
            json_path: 'system.time.timezone'
        },
        'summertime': {
            type: 'string',
            json_path: 'system.time.summertime'
        }
    }
};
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
        var update_3d_timeout = 1600;
        var INIT_3D_MAX = 3;
        var init_3d_retry = INIT_3D_MAX;
        var freq = 300;
        var country_new = false;
        var resiverSettings = {},
            SATList = {},
            TERList = {},
            CABList = {};
        var dmd, xhr, mux_list_array_new, sat_list_array, tp_list_array, satellites, terrestrial, cable, country_id;
        var findMode = 'snr';
        var first_load = true;
        var selSAT = document.getElementById("my_select");
        if ($('#finder').hasClass('s')) {
            dmd = 0
        }
        else if ($('#finder').hasClass('t')) {
            dmd = 1
        }
        else if ($('#finder').hasClass('c')) {
            dmd = 2
        }
        $('#title_header').on('click touch', function (event) {
            $('#finder').toggleClass('open-infos');
            event.preventDefault();
            return false;
        });

        function frequency_change(event) {
            if (dmd == 0) {
                v = $('#frequency').val();
                lnb_type = SATList.sat_list[selSAT.selectedIndex].lnb_type;
                if (lnb_type > 0) {
                    $('#22k option').each(function (id, el) {
                        if ($(el).attr('data-last-text') == '' || $(el).attr('data-last-text') == undefined) $(el).attr('data-last-text', $(el).text());
                        $(el).text(resolveMLStringId('tuning_antenna_18'));
                    });
                    $('#22k option[value="auto"]').hide();
                    $('#22k').addClass('disabled-default').prop('disabled', true).attr('disabled', true);
                }
                else {
                    $('#22k option').each(function (id, el) {
                        if ($(el).attr('data-last-text') != '' && $(el).attr('data-last-text') != undefined) $(el).text($(el).attr('data-last-text'));
                    });
                    $('#22k option[value="auto"]').hide();
                }
            }
        }
        $('#frequency').on('change', frequency_change);
        $('#3d').on('change', function (event) {
            set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
            localStorage['3d_' + hw_id + '_' + set_id] = $(this).val();
            if ($(this).val() == 'off') {
                $('#spectrum_only_5').addClass('hide-me');
                $('#serial').parent().addClass('hide-me');
            }
            else {
                $('#spectrum_only_5').removeClass('hide-me');
                $('#serial').parent().removeClass('hide-me');
            }
            if ($('#my_tpselect').val() != undefined) {
                $('#my_tpselect').trigger('change');
            }
            remove_disabled();
        });
        var nit_names = [],
            nit_names_2 = {},
            nit_datas = [],
            nit_original_network_id, nit_stream_id;
        var update_3d_lnb_timer = Date.now();
        var update_3d_timeout = 1000;
        var INIT_3D_MAX = 3;
        var init_3d_retry = INIT_3D_MAX;
        var j_;
        //---------------------------------------------------------------------
        //console.log(production_1)
        j_ = production_1;
        if (localStorage['lnb_3d_calibration']) $('#serial').val(localStorage['lnb_3d_calibration']);
        $('.serial-wrapper-text').parent().removeClass('hide-on-load');
        //======================================================================
        $('#serial').on('focusin', function (event) {
            $(this).parents('.wrapper-group').addClass('active');
            event.preventDefault();
            return false;
        });
        $('.ip_ok').on('click touch', function (event) {
            v___ = $('#serial').val();
            $('.serial-wrapper-text').removeClass('error');
            err_ = false;
            searched = false;
            if (v___ == '') {
                localStorage['alfa_correction'] = 0;
                localStorage['beta_correction'] = 0;
                localStorage['gamma_correction'] = 0;
                localStorage['lnb_3d_calibration'] = '';
            }
            else {
                if (v___.length != 10) {
                    $('.serial-wrapper-text').addClass('error');
                    return false;
                }
                year = parseInt(v___.substr(0, 4));
                if (parseInt(v___.substr(4, 6)) == 0) {
                    $('.serial-wrapper-text').addClass('error');
                    return false;
                }
                j_.serials.forEach(function (el, id) {
                    // console.log(err_, searched);
                    if (err_ || searched) return;
                    if (el.date == year) {
                        if (el.volume != el.abg.length) {
                            err_ = true;
                            $('.serial-wrapper-text').addClass('error');
                            return false;
                        }
                        ind_ = parseInt(v___.substr(4, 6));
                        if (ind_ > el.volume) {
                            err_ = true;
                            $('.serial-wrapper-text').addClass('error');
                            return false;
                        }
                        if (ind_ == 0) {
                            err_ = true;
                            $('.serial-wrapper-text').addClass('error');
                            return false;
                        }
                        ind_ -= 1;
                        el_ = el.abg[ind_];
                        if (el_.length != 6) {
                            err_ = true;
                            $('.serial-wrapper-text').addClass('error');
                            return false;
                        }
                        if (parseInt('0x' + el_.substr(0, 2)) > 127) localStorage['alfa_correction'] = (parseInt('0x' + el_.substr(0, 2)) / 10 - 25.6).toFixed(1);
                        else localStorage['alfa_correction'] = parseInt('0x' + el_.substr(0, 2)) / 10;
                        if (parseInt('0x' + el_.substr(2, 2)) > 127) localStorage['beta_correction'] = (parseInt('0x' + el_.substr(2, 2)) / 10 - 25.6).toFixed(1);
                        else localStorage['beta_correction'] = parseInt('0x' + el_.substr(2, 2)) / 10;
                        if (parseInt('0x' + el_.substr(4, 2)) > 127) localStorage['gamma_correction'] = (parseInt('0x' + el_.substr(4, 2)) / 10 - 25.6).toFixed(1);
                        else localStorage['gamma_correction'] = parseInt('0x' + el_.substr(4, 2)) / 10;
                        localStorage['lnb_3d_calibration'] = v___;
                        searched = true;
                    }
                });
                if (!searched && !err_) {
                    err_ = true;
                    $('.serial-wrapper-text').addClass('error');
                    return false;
                }
            }
            if (!err_) {
                remove_disabled();
                $('.active').removeClass('active');
            }
            event.preventDefault();
            return false;
        });
        $('.ip_cancel').on('click touch', function (event) {
            console.log($('#serial', $(event.target).parent()).val());
            $('#serial').val(localStorage['lnb_3d_calibration']);
            $('.serial-wrapper-text').removeClass('error');
            remove_disabled();
            $('.active').removeClass('active');
            event.preventDefault();
            return false;
        });
        $('#serial').on('keyup', function (event) {
            val = $(this).val();
            remove_chars = [];
            mantis_i = 0;
            if (dmd == 2) mantis_i = 6;
            end_input = false;
            for (i = 0; i < val.length; i++) {
                if (val[i].match(/\d/)) {
                    mantis_i++;
                    if (mantis_i > 10) {
                        end_input = true;
                        remove_chars.push(i);
                    }
                }
                else {
                    remove_chars.push(i);
                }
            }
            if (remove_chars.length > 0) {
                remove_chars.forEach(function (deleted_id, id) {
                    val = val.slice(0, deleted_id);
                });
                $(this).val(val);
            }
            if (end_input) $('.ip_ok').trigger('touch').trigger('focus');
        });
        //-----------------------------------start confing --------------------
        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                    resiverSettings_ = JSON.parse(jqXHR.responseText);
                    $.extend(true, resiverSettings, resiverSettings_);
                    if (dmd == 1) {
                        //console.log(resiverSettings.settings.dvbt_info.countries, resiverSettings);
                        $('#country').children().remove();
                        resiverSettings.settings.dvbt_info.countries.forEach(function (el, id) {
                            if (el.name == resiverSettings.settings.dvbt_info.country) country_id = el.id
                            $('#country').append('<option value="' + el.id + '">' + el.name + '</option>');
                        });
                        $('#country').val(country_id);
                        console.log(resiverSettings.settings.dvbt_info.country, country_id);
                    }
                    if (dmd == 0) {
                        $('#frequency').children().remove();
                        resiverSettings.settings.lnb_list.forEach(function (el, id) {
                            var val = el.lnb_low_freq + '/' + el.lnb_high_freq;
                            $('#frequency').append('<option value="' + val + '">' + val + '</option>');
                        });
                    }
                    //------------------- get sat list -----------------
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
                            $.extend(true, TERList, returnSATList);
                        }
                        else if (dmd == 2) {
                            returnSATList.sat_list.forEach(function (item, index) {
                                if (item.sat_mode == 2) cable.push(item);
                            });
                            returnSATList.sat_list = cable;
                            returnSATList.sat_num = cable.length;
                            $.extend(true, CABList, returnSATList);
                        };
                        console.log(returnSATList);
                        //--------------------------------------------------------------
                        function satListSelected() {
                            if (selSAT.selectedIndex == -1) selSAT.selectedIndex = 0;
                            set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                            if (localStorage['3d_' + hw_id + '_' + set_id]) $('#3d').val(localStorage['3d_' + hw_id + '_' + set_id]);
                            else $('#3d').val('off');
                            $('#3d').trigger('change');
                            localStorage['SATList'] = $('#my_select').val();
                            v = SATList.sat_list[selSAT.selectedIndex].lnb_low_freq + '/' + SATList.sat_list[selSAT.selectedIndex].lnb_high_freq;
                            $('#frequency').val(v);
                            SATList.sat_list[selSAT.selectedIndex].lnb_type = __stb_porting_get_lnb_type(SATList.sat_list[selSAT.selectedIndex].lnb_low_freq, SATList.sat_list[selSAT.selectedIndex].lnb_high_freq, 0);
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
                                //-----------------------------------------------------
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
                        //-------------------------------------------------------------
                        if (dmd == 0) {
                            setSatListLast();
                        }
                        else if (dmd == 1) {
                            terListSelected();
                        }
                        else if (dmd == 2) {
                            cabListSelected();
                        }
                        //---------------------------------------------------------------
                        function check_frequency_list() {
                            if (dmd == 0) {
                                lnb_type = SATList.sat_list[selSAT.selectedIndex].lnb_type;
                                if (lnb_type > 0) {
                                    $('#22k').addClass('disabled-default').prop('disabled', true).attr('disabled', true);
                                }
                                else {
                                    $('#22k').removeClass('disabled-default').prop('disabled', false).attr('disabled', false);
                                }
                            }
                            frequency_change();
                        }

                        function tpListSelected(e) {
                            check_frequency_list();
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
                                vl = TERList.sat_list[0].lnb_power == 0 ? 'auto' : (TERList.sat_list[0].lnb_power == 1 ? '13V' : '18V');
                                $('#pwr_5v').val(vl);
                                // console.log('pwr_5v,2 val=', vl, 'lnb_power=', TERList.sat_list[0].lnb_power);
                            }
                            else if (dmd == 2) {
                                localStorage['my_tpselect_c'] = $("#my_tpselect").val();
                                console.log('my_tpselect_c id=', localStorage['my_tpselect_c']);
                                if (selTP.length > 0) {
                                    mid_freq = +tp_list_array[selTP.selectedIndex].freq.toString().slice(0, -3);
                                    sr = tp_list_array[selTP.selectedIndex].sr;
                                    /*
                                    $('#sr').val(sr);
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
                                if (SATList.sat_list[selSAT.selectedIndex].lnb_type == 2) $('#22k').val('auto');
                                else $('#22k').val(SATList.sat_list[selSAT.selectedIndex].tone == 0 ? 'off' : 'on');
                                $('#power').val(SATList.sat_list[selSAT.selectedIndex].lnb_power == 0 ? 'auto' : (SATList.sat_list[selSAT.selectedIndex].lnb_power == 1 ? '13V' : '18V'));
                                $('*[id="diseqc1.0"]').val(SATList.sat_list[selSAT.selectedIndex]['diseqc10_port'] == 0 ? 'disabled' : SATList.sat_list[selSAT.selectedIndex]['diseqc10_port']);
                                $('*[id="diseqc1.1"]').val(SATList.sat_list[selSAT.selectedIndex]['diseqc11_port'] == 0 ? 'disabled' : SATList.sat_list[selSAT.selectedIndex]['diseqc11_port']);
                                $('#motor').val((SATList.sat_list[selSAT.selectedIndex]['motor_type'] == 0) ? 'disabled' : (SATList.sat_list[selSAT.selectedIndex]['motor_type'] == 1 ? 'diseqc1.2' : 'USALS'));
                                localStorage['my_tpselect'] = $("#my_tpselect").val();
                                //console.log('my_tpselect id=', localStorage['my_tpselect']);
                                ton = $('#22k').val();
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
                                    pow = $('#power').val();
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
                                    // $('#lm_db').text('0');
                                }
                                //  smart_lnb_enabled = $('#3d').val() == 'auto' ? 1 : 0;
                                set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                                smart_lnb_enabled = get_set_3d_val(set_id) == 'auto' ? 1 : 0;
                                cfg_data = '&state=on&mode=' + findMode + '&freq=' + mid_freq + '&sr=' + sr + '&pol=' + pol_ + '&tone=' + tone.enabled + '&smart_lnb_enabled=' + smart_lnb_enabled + '&dmd=' + dmd + '&diseqc_hex=' + dsq_msg + fft_text;
                            }
                            $('#carrier_offset').text('-').parent().addClass('red');
                            set_carrier_offset(-99999999, dmd);
                            set_lm_db(0);
                            freq = 300;
                            newfrq();
                            sendAjaxToResiverCustomUrl(url_to_command('initSmartSNR') + cfg_data, 'get', {}, function (jqXHR) {
                                setTimeout(function () {
                                    console.log('is_event_start=', is_event_start);
                                    start_my_event_for_n();
                                }, 100);
                            });
                        }
                        //---------------------------------------------------------------
                        $('#my_tpselect').on('change', function (event) {
                            //   console.log("change tp list selected");
                            update_3d_lnb_timer = Date.now();
                            update_3d_timeout = 1600;
                            init_3d_retry = INIT_3D_MAX;
                            tpListSelected();
                        });
                        //---------------------------------------------------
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
                                            snr_minus_lm(measure.snr, measure.lm_snr, dmd);
                                            set_cn(measure.snr);
                                            freq = 300 + +((+measure.lm_snr * 100).toFixed(0));
                                            newfrq();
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
                                });
                            }, 500);
                        }
                        //-----------------------------------------------------------
                        function power_to_int(power_string) {
                            power_int = {};
                            power_int['auto'] = 0;
                            power_int['13V'] = 1;
                            power_int['18V'] = 2;
                            return power_int[power_string];
                        }

                        function tone_to_int(tone_string) {
                            tone_int = {};
                            tone_int['auto'] = 0;
                            tone_int['on'] = 1;
                            tone_int['off'] = 0;
                            return tone_int[tone_string];
                        }

                        function motor_to_int(motor_string) {
                            motor_int = {};
                            motor_int['disabled'] = 0;
                            motor_int['diseqc1.2'] = 1;
                            motor_int['USALS'] = 2;
                            return motor_int[motor_string];
                        }

                        function motor_to_mode(motor_string) {
                            motor_int = {};
                            motor_int['disabled'] = 'disabled';
                            motor_int['diseqc1.2'] = 'diseqc1.2';
                            motor_int['USALS'] = 'diseqc1.3';
                            return motor_int[motor_string];
                        }
                        //-----------------------------------------------------------------
                        if (dmd == 0) {
                            sel.on('change', function (event) {
                                //    console.log("change sat->tp list selected");
                                update_3d_lnb_timer = Date.now();
                                update_3d_timeout = 1600;
                                init_3d_retry = INIT_3D_MAX;
                                satListSelected();
                            });
                        }
                        if (dmd == 1) $('#country').on('change', function (event) {
                            country_new = true;
                        });
                        if (dmd == 2) $('#sr').on('change', function (event) {
                            remove_disabled();
                        });
                        // if (dmd == 2) $('#sr, #qam').on('change', function (event) {
                        $('#frequency, #22k, #power, select[id="diseqc1.0"], select[id="diseqc1.1"], #motor, #country, #pwr_5v').on('change', function (event) {
                            if (dmd == 1) {
                                ind = 0;
                                ind_full = 0;
                                $('select').removeAttr('disabled').removeClass('disabled-active');
                                console.log(mux_list_array_new);
                                resiverSettings.settings.dvbt_info.country = $('#country option:selected').text();
                                remove_disabled();
                                //console.log(TERList);
                                TERList.sat_list[0].lnb_power = $('#pwr_5v').val() == 'auto' ? 0 : ($('#pwr_5v').val() == '13V' ? 1 : 1);
                                resiverSettings.settings.satellite_list[ind_full].setup.power = $('#pwr_5v').val();
                                console.log('lnb_power=', TERList.sat_list[0].lnb_power, $('#pwr_5v').val(), $('#pwr_5v option:selected').text());
                                console.log(resiverSettings);
                            }
                            else if (dmd == 2) {
                                ind = 0;
                                ind_full = 1;
                                console.log('cable mode cfg update???');
                            }
                            else if (dmd == 0) {
                                ind = selSAT.selectedIndex;
                                ind_full = (resiverSettings.settings.satellite_list.length - SATList.sat_list.length) + selSAT.selectedIndex;
                                frequency = $('#frequency').val();
                                frequency = frequency.split('/');
                                frequency_l = parseInt(frequency[0]);
                                frequency_h = parseInt(frequency[1]);
                                _22k = $('#22k').val();
                                power = $('#power').val();
                                diseqc10 = $('select[id="diseqc1.0"]').val();
                                diseqc11 = $('select[id="diseqc1.1"]').val();
                                motor = $('#motor').val();
                                sat_list_array[ind].lnb_low_freq = frequency_l;
                                sat_list_array[ind].lnb_high_freq = frequency_h;
                                sat_list_array[ind].tone = tone_to_int(_22k);
                                sat_list_array[ind].lnb_power = power_to_int(power);
                                sat_list_array[ind].diseqc10_port = diseqc10 == 'disabled' ? 0 : diseqc10;
                                sat_list_array[ind].diseqc11_port = diseqc11 == 'disabled' ? 0 : diseqc11;
                                sat_list_array[ind].motor_type = motor_to_int(motor);
                                resiverSettings.settings.satellite_list[ind_full].setup.lnb_low_freq = frequency_l;
                                resiverSettings.settings.satellite_list[ind_full].setup.lnb_high_freq = frequency_h;
                                resiverSettings.settings.satellite_list[ind_full].setup.tone = _22k;
                                resiverSettings.settings.satellite_list[ind_full].setup.power = power;
                                resiverSettings.settings.satellite_list[ind_full].setup['diseqc1.0'] = diseqc10;
                                resiverSettings.settings.satellite_list[ind_full].setup['diseqc1.1'] = diseqc11;
                                resiverSettings.settings.satellite_list[ind_full].setup.motor.mode = motor;
                                resiverSettings.settings.satellite_list[ind_full].setup.motor.type = motor_to_mode(motor);
                                resiverSettings.settings.satellite_list[ind_full].lnb_type = __stb_porting_get_lnb_type(SATList.sat_list[selSAT.selectedIndex].lnb_low_freq, SATList.sat_list[selSAT.selectedIndex].lnb_high_freq, 0);
                                SATList.sat_list[selSAT.selectedIndex].lnb_type = resiverSettings.settings.satellite_list[ind_full].lnb_type;
                                SATList.sat_list[selSAT.selectedIndex].lnb_low_freq = frequency_l;
                                SATList.sat_list[selSAT.selectedIndex].lnb_high_freq = frequency_h;
                                SATList.sat_list[selSAT.selectedIndex].tone = tone_to_int(_22k);
                                SATList.sat_list[selSAT.selectedIndex].lnb_power = power_to_int(power);
                                SATList.sat_list[selSAT.selectedIndex].diseqc10_port = diseqc10 == 'disabled' ? 0 : diseqc10;
                                SATList.sat_list[selSAT.selectedIndex].diseqc11_port = diseqc11 == 'disabled' ? 0 : diseqc11;
                                SATList.sat_list[selSAT.selectedIndex].motor_type = motor_to_int(motor);
                            }
                            resiverSettings__ = {};
                            resiverSettings__.settings = {};
                            $.extend(true, resiverSettings__.settings, resiverSettings.settings);
                            resiverSettings__.settings.satellite_list = [];
                            ss__ = {};
                            $.extend(true, ss__, resiverSettings.settings.satellite_list[ind_full]);
                            delete ss__['lnb_list'];
                            resiverSettings__.settings.satellite_list[0] = ss__;
                            resiverSettings__.settings.satellite_list[0].name = toUnicode(resiverSettings__.settings.satellite_list[0].name);
                            /*
                            if (dmd == 1 && resiverSettings.tp_list != undefined && resiverSettings.tp_list.length != 0) {
                                resiverSettings__.tp_list = {};
                                $.extend(true, resiverSettings__.tp_list, resiverSettings.tp_list);
                            }
                            */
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
                                };
                                if (country_new == true) {
                                    country_new = false;
                                    terListSelected();
                                }
                                else {
                                    console.log("change cfg->tp list selected");
                                    update_3d_lnb_timer = Date.now();
                                    update_3d_timeout = 1600;
                                    init_3d_retry = INIT_3D_MAX;
                                    tpListSelected();
                                }
                            });
                        });
                        //-----------------------------------------------------------------
                    });
                    //---------------------------------------------------
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;
        //--------------------sine beep init-------------------------------------
        var mode = 'sine';
        var vol = 1;
        const play = 'images/sound_on.png';
        const stop = 'images/sound_off.png';

        function newfrq() {
            // console.log(freq);
            if ($('.sound_icon').attr('src') == play) oscillator.frequency.value = freq
        }
        //---------------------------click beep switcher--------------------------
        $('.sound_icon').on('click touch', function () {
            if ($('.sound_icon').attr('src') == stop) {
                $('.sound_icon').attr('src', play);
                audioCtx = new(window.AudioContext || window.webkitAudioContext)();
                gainNode = audioCtx.createGain();
                gainNode.gain.value = vol;
                gainNode.connect(audioCtx.destination);
                oscillator = audioCtx.createOscillator();
                oscillator.type = mode;
                oscillator.frequency.value = freq;
                oscillator.connect(gainNode);
                oscillator.start()
            }
            else {
                $('.sound_icon').attr('src', stop)
                oscillator.stop()
            }
        });
        //------------------------------------------------------------------------
    })
})(jQuery);
