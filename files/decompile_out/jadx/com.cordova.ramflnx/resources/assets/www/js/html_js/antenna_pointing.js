//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
    (function ($) {
        $(function () {
            var is_event_start = false;
            var update_3d_lnb_timer = Date.now();
            var update_3d_timeout = 1600;
            var INIT_3D_MAX = 3;
            var init_3d_retry = INIT_3D_MAX;
            var blind_scan_on_success = false;
            var blind_scan_on_success_datas = {};
            var geo_error_code = -1;
            var findMode = 'spectrum',
                lastmode = "3d_",
                d3_select = 'off';
            var freq = 300;
            var dmd = 0;
            var SATList = {},
                antenns = {},
                resiverSettings = {},
                tone = {
                    enabled: 0
                },
                mid_freq, sr, cmd_4bit, dsq_msg, sat_list_array, tp_list_array, k = 0;
            var selSAT = $("#my_select")[0];
            var selTP = $("#my_tpselect")[0];
            if (localStorage['SATList'] != undefined) {
                lastmode += localStorage['SATList']
                d3_select = localStorage[lastmode];
            }
            //console.log(lastmode)
            if (d3_select == 'off') {
                $('#spectrum_only_5').addClass('hide-me');
                $('#antenna, #antenna_name').parents('.wrapper-group').hide();
                $('#bg2t-wrapper').hide();
            }
            else if (d3_select == 'auto') {
                $('#spectrum_only_5').removeClass('hide-me');
                $('#antenna, #antenna_name').parents('.wrapper-group').show();
                $('#bg2t-wrapper').show();
            }
            var startPos = {
                coords: {
                    latitude: 0,
                    longitude: 0
                }
            };
            if ((localStorage['latitude'] != undefined) && (localStorage['longitude'] != undefined)) {
                startPos.coords.latitude = +localStorage['latitude'];
                startPos.coords.longitude = +localStorage['longitude'];
            }
            var tilt_var = 0;
            var elevation_var = 0;
            var geoOptions = {
                maximumAge: 5 * 60 * 1000,
                timeout: 10000
            };
            var map;
            var map_view = undefined;
            var map_init = false;
            //-----------------------------------------------------------------------
            var geoSuccess = function (position) {
                $('.text-map-error-1, .text-map-error-2, .text-map-error-3').hide();
                $('#map_frame, .line-dot, .dot-dot').show();
                if (position.coords.latitude > 0) {
                    latitude = position.coords.latitude;
                    if (latitude.toString().length > 7) $('#latitude').val(latitude.toFixed(7));
                    else $('#latitude').val(latitude);
                    $('#latitude_symbol').val('N');
                }
                else {
                    latitude = position.coords.latitude * -1;
                    if (latitude.toString().length > 7) $('#latitude').val(latitude.toFixed(7));
                    else $('#latitude').val(latitude);
                    $('#latitude_symbol').val('S');
                    latitude = latitude * -1;
                }
                startPos.coords.latitude = latitude;
                if (position.coords.longitude > 0) {
                    longitude = position.coords.longitude;
                    if (longitude.toString().length > 7) $('#longitude').val(longitude.toFixed(7));
                    else $('#longitude').val(longitude);
                    $('#longitude_symbol').val('E');
                }
                else {
                    longitude = position.coords.longitude * -1;
                    if (longitude.toString().length > 7) $('#longitude').val(longitude.toFixed(7));
                    else $('#longitude').val(longitude);
                    $('#longitude_symbol').val('W');
                    longitude = longitude * -1;
                }
                startPos.coords.longitude = longitude;
                localStorage['latitude'] = startPos.coords.latitude;
                localStorage['longitude'] = startPos.coords.longitude;
                if ($('#map_frame').is(':visible')) init_map();
                setCoordinates();
            };
            var geoInt_id = undefined;
            $('#coord-type').on('change', function (event) {
                if ($(this).val() == 'auto') {
                    $('body').addClass('geo-auto').removeClass('geo-manual');
                    $('#latitude, #latitude_symbol, #longitude, #longitude_symbol').addClass('disabled-default').prop('disabled', true).attr('disabled', true);
                    if (geoInt_id == undefined) {
                        geoInt_id = setInterval(function () {
                            navigator.geolocation.getCurrentPosition(geoSuccess, geoError, geoOptions);
                        }, 250);
                    }
                }
                else {
                    $('body').removeClass('geo-auto').addClass('geo-manual');
                    geo_error_code = -1;
                    clearInterval(geoInt_id);
                    geoInt_id = undefined;
                    $('#latitude, #latitude_symbol, #longitude, #longitude_symbol').removeClass('disabled-default').prop('disabled', false).attr('disabled', false);
                    $('.text-map-error-1, .text-map-error-2, .text-map-error-3').hide();
                    $('#map_frame, .line-dot, .dot-dot').show();
                    if ((localStorage['latitude'] != undefined) && (localStorage['longitude'] != undefined)) {
                        startPos.coords.latitude = +localStorage['latitude'];
                        startPos.coords.longitude = +localStorage['longitude'];
                        geoSuccess(startPos);
                    }
                }
                localStorage['coord_type'] = $(this).val();
                remove_disabled();
                if ($('#map_frame').is(':visible')) init_map();
                if (geo_error_code == -1) setCoordinates();
                ///----------------------------------
                var ants = antenna_list;
                if (localStorage['antenns'] == undefined) localStorage['antenns'] = -1
                var i__ = +localStorage['antenns'];
                if (localStorage['antenna_name'] == undefined) localStorage['antenna_name'] = -1
                var i_ = +localStorage['antenna_name'];
                //var ants = JSON.parse(localStorage['added_dish']);
                //console.log(ants);
                if (i_ == -1) {
                    //    console.log("-.-");
                    $('#antenna_smeshenie').val('-.-');
                    $('.add-dish').removeClass('hide-me');
                }
                else {
                    $('#antenna_smeshenie').val(ants.dish_list[i__].model[i_].offset.toFixed(1));
                    $('.add-dish').addClass('hide-me');
                }
                elevation_is_disable_by_value(i_);
                event.preventDefault();
                //--------------
            });
            if (!localStorage['coord_type']) localStorage['coord_type'] = 'auto';
            $('#coord-type').val(localStorage['coord_type']);
            $('#coord-type').trigger('change');

            function setCoordinates() {
                $('#map_frame, .line-dot, .dot-dot').hide();
                if (geo_error_code != -1) {
                    return false;
                }
                if (startPos == undefined && startPos == undefined) {
                    return false;
                }
                if (startPos.coords == undefined && startPos.coords == undefined) {
                    return false;
                }
                if (startPos.coords.latitude == undefined && startPos.coords.longitude == undefined) {
                    return false;
                }
                if ((startPos.coords.latitude == 0 && startPos.coords.longitude == 0) || (startPos.coords.latitude == '' && startPos.coords.longitude == '')) {
                    return false;
                }
                if ($('#my_select')[0].selectedIndex == -1) return;
                $('#map_frame, .line-dot, .dot-dot').show();
                s_g = parseFloat(SATList.sat_list[$('#my_select')[0].selectedIndex].sat_degree);
                if (SATList.sat_list[$('#my_select')[0].selectedIndex].direction == 'W') {
                    s_g *= -1.0;
                }
                a = azimuth(s_g, startPos.coords.latitude, startPos.coords.longitude).toFixed(1);
                $('#azimut').val(a);
                ev = elevation(s_g, startPos.coords.latitude, startPos.coords.longitude);
                $('#ugol_mesta').val(ev);
                p = tilt(s_g, startPos.coords.latitude, startPos.coords.longitude).toFixed(1);
                $('#povorot_conventora').val(p);
                $('.line-dot').css('transform', 'rotate(' + (180 + parseFloat(a)) + 'deg)');
                ptrs_l = $('.bg2').width() / 180;
                ptrs = +p;
                $('.bg2').css('margin-left', ptrs * ptrs_l);
                tilt_var = p;
                elevation_var = (ev == '< 1' ? 1 : ev);
                if ($('#latitude_symbol').val() == 'N') $('body').addClass('north').removeClass('south');
                else $('body').addClass('south').removeClass('north');
            }

            function check_geo_on() {
                if ($('.line-dot').attr('disabled') == true) {}
            }
            var geoError = function (error) {
                console.log('Error occurred. Error code: ' + error.code, error.message);
                geo_error_code = error.code;
                $('.text-map-error-1, .text-map-error-2, .text-map-error-3').hide();
                $('#map_frame, .line-dot, .dot-dot').hide();
                //   console.log($('.dot-dot').attr('style'));
                if ($('.dot-dot').attr('style') == "display: none;") console.log("none")
                $('body').removeClass('south');
                $('body').removeClass('north');
                switch (error.code) {
                case 1:
                case '1':
                    $('.text-map-error-1').show();
                    break;
                case 2:
                case '2':
                    $('.text-map-error-2').show();
                    break;
                case 3:
                case '3':
                    $('.text-map-error-3').show();
                    break;
                }
                $('#latitude').val("");
                $('#longitude').val("");
                $('#azimut').val("");
                $('#ugol_mesta').val("");
                $('#povorot_conventora').val("");
                $('.bg2').css('margin-left', 0);
                if ($('#antenna_name').val() == -1 || $('#antenna_name').val() == '-1') $('#antenna_smeshenie').val('-.-');
                //  clearInterval(geoInt_id);
                //  geoInt_id = undefined;
                // error.code can be:
                //  -1: geo ok
                //   0: unknown error
                //   1: permission denied
                //   2: position unavailable (error response from location provider)
                //   3: timed out
            };
            $('#map_frame, .line-dot, .dot-dot').hide();
            if (localStorage['coord_type'] == 'auto') {
                navigator.geolocation.getCurrentPosition(geoSuccess, geoError, geoOptions);
            }
            else {
                if ((localStorage['latitude'] != undefined) && (localStorage['longitude'] != undefined)) {
                    startPos.coords.latitude = +localStorage['latitude'];
                    startPos.coords.longitude = +localStorage['longitude'];
                    geoSuccess(startPos);
                }
            }
            $('#latitude, #longitude').on('focusin', function (event) {
                $(this).parents('.row').addClass('active');
            });
            $('#latitude, #longitude').on('keyup', function (event) {
                val = $(this).val();
                remove_chars = [];
                mantis = false;
                mantis_i = 0;
                end_input = false;
                for (i = 0; i < val.length; i++) {
                    if (val[i].match(/\d/)) {
                        if (mantis) {
                            mantis_i++;
                            if (mantis_i > 7) {
                                end_input = true;
                                remove_chars.push(i);
                            }
                        }
                    }
                    else if (val[i] == '.') {
                        mantis = true;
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
                if (val > 180) {
                    val = 180.0;
                    $(this).val(val);
                }
                if (val < 0) {
                    val = 0.0;
                    $(this).val(val);
                }
                if (end_input) $('.ip_ok').trigger('touch');
            });
            $('#latitude, #latitude_symbol, #longitude, #longitude_symbol').on('change', function (event) {
                startPos.coords.latitude = parseFloat($('#latitude').val());
                //    console.log(startPos.coords.latitude);
                if ($('#latitude_symbol').val() == 'S' && startPos.coords.latitude > 0) startPos.coords.latitude = startPos.coords.latitude * -1;
                else if (startPos.coords.latitude < 0 && $('#latitude_symbol').val() == 'N') startPos.coords.latitude = startPos.coords.latitude * -1;
                localStorage['latitude'] = startPos.coords.latitude;
                startPos.coords.longitude = parseFloat($('#longitude').val());
                if ($('#longitude_symbol').val() == 'W' && startPos.coords.longitude > 0) startPos.coords.longitude = startPos.coords.longitude * -1;
                else if (startPos.coords.longitude < 0 && $('#longitude_symbol').val() == 'E') startPos.coords.longitude = startPos.coords.longitude * -1;
                localStorage['longitude'] = startPos.coords.longitude;
                setCoordinates();
                remove_disabled();
                $(this).parents('.row').removeClass('active');
                if (
                    (startPos.coords.longitude != undefined && startPos.coords.latitude != undefined) || ((startPos.coords.longitude != '' && startPos.coords.latitude != '') && (startPos.coords.longitude != 0 && startPos.coords.latitude != 0))) {
                    init_map();
                }
                event.preventDefault();
                return false;
            });

            function init_map() {
                if (map_init) {
                    map_destroy();
                    return false;
                }
                map_init = true;
                var zoom = 17;
                var layers = [
        new ol.layer.Tile({
                        source: new ol.source.OSM()
                    })
      ];
                // console.log(startPos.coords.longitude, startPos.coords.latitude);
                map_view = new ol.View({
                    center: ol.proj.fromLonLat([startPos.coords.longitude, startPos.coords.latitude]),
                    zoom: zoom
                });
                map = new ol.Map({
                    target: 'map_frame',
                    layers: layers,
                    view: map_view
                });
            }

            function map_destroy() {
                if (map_view == undefined) map_view = map.getView();
                map_view.setCenter(ol.proj.fromLonLat([startPos.coords.longitude, startPos.coords.latitude]));
            }
            //===================================================
            $('#antenna').val(-1);
            if (localStorage['antenns'] == undefined) localStorage['antenns'] = -1;
            //   console.log(localStorage['antenns']);
            var c__ = document.getElementById("spectrum");
            var g__ = document.getElementById("lpg_db_line");
            var ctx = c__.getContext('2d');
            var dtx = g__.getContext('2d');

            function elevation_is_disable_by_value(value) {
                //console.log("value=", value);
                if (value == -1) {
                    block_elevation();
                    //console.log("block_elevation");
                }
                else {
                    unblock_elevation();
                    //console.log("unblock_elevation");
                }
            }
            $('#antenna').on('change', function (event) {
                index = $(this).val();
                $('#antenna_name option').remove();
                if (index == -1 || index == '-1') {
                    $('.add-dish').removeClass('hide-me');
                }
                else {
                    $('.add-dish').addClass('hide-me');
                }
                if (index != -1 || index != '-1') {
                    $('#antenna_name').append('<option value="-1">' + resolveMLStringId('antenna_pointing_31') + '</option>');
                    antenns.dish_list[index].model.forEach(function (el_, id_) {
                        $('#antenna_name').append('<option value="' + id_ + '">' + el_.name + '</option>');
                    });
                }
                else {
                    $('#antenna_name').append('<option value="-1">' + resolveMLStringId('antenna_pointing_32') + '</option>');
                }
                localStorage['antenns'] = $('#antenna').val();
                if (!first_load) $('#antenna_name').trigger('change');
                remove_disabled();
                setCoordinates();
                event.preventDefault();
                return false;
            });
            $('#antenna_name').on('change', function (event) {
                index__ = $('#antenna').val();
                if (index__ == -1) $('#antenna_name').val(-1);
                index_ = $('#antenna_name').val();
                //       console.log("manufacturer", index__);
                //       console.log("dish name", index_);
                //       console.log("dish index", antenns);
                //       console.log("manufacturer index", antenns.dish_list[index__]);
                if ((index_ == -1) || (index_ == '-1') /* || ($('.dot-dot').attr('style') == "display: none;")*/ ) {
                    //    console.log("-.-");
                    $('#antenna_smeshenie').val('-.-');
                    $('.add-dish').removeClass('hide-me');
                }
                else {
                    $('#antenna_smeshenie').val(antenns.dish_list[index__].model[index_].offset.toFixed(1));
                    $('.add-dish').addClass('hide-me');
                }
                elevation_is_disable_by_value(index_);
                localStorage['antenna_name'] = index_;
                remove_disabled();
                setCoordinates();
                event.preventDefault();
                return false;
            });
            var first_load = true;

            function setLastTpList() {
                //console.log(localStorage['my_tpselect']);
                if (!first_load) return;
                first_load = false;
                if (localStorage['my_tpselect'] != undefined) $("#my_tpselect").val(localStorage['my_tpselect']);
            }

            function setSatListLast() {
                if (localStorage['SATList'] != undefined) $('#my_select').val(localStorage['SATList']);
                satListSelected();
            }

            function satListSelected() {
                //console.log(selSAT.selectedIndex);
                if (selSAT.selectedIndex == -1) selSAT.selectedIndex = 0;
                setCoordinates();
                blind_scan_on_success = false;
                init_3d_retry = INIT_3D_MAX;
                if (!first_load) localStorage['SATList'] = $('#my_select').val();
                d3_select_val = '';
                set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                d3_select_val = get_set_3d_val(set_id);
                if (d3_select_val == 'off' || d3_select_val == undefined) {
                    $('#spectrum_only_5').addClass('hide-me');
                    $('#antenna, #antenna_name').parents('.wrapper-group').hide();
                    $('#bg2t-wrapper').hide();
                }
                else if (d3_select_val == 'auto') {
                    $('#spectrum_only_5').removeClass('hide-me');
                    $('#antenna, #antenna_name').parents('.wrapper-group').show();
                    $('#bg2t-wrapper').show();
                    // show bars and go to 3d mode
                    init_3d_retry = INIT_3D_MAX;
                }
                v = SATList.sat_list[selSAT.selectedIndex].lnb_low_freq + '/' + SATList.sat_list[selSAT.selectedIndex].lnb_high_freq;
                $('#frequency').val(v);
                if (SATList.sat_list[selSAT.selectedIndex].lnb_type == 2) $('#22k').val('auto');
                else $('#22k').val(SATList.sat_list[selSAT.selectedIndex].tone);
                tone.enabled = SATList.sat_list[selSAT.selectedIndex].tone;
                $('#power').val((SATList.sat_list[selSAT.selectedIndex].lnb_power == 0) ? 'auto' : SATList.sat_list[selSAT.selectedIndex].lnb_power);
                $('*[id="diseqc1.0"]').val(SATList.sat_list[selSAT.selectedIndex]['diseqc10_port'] == 0 ? 'disabled' : SATList.sat_list[selSAT.selectedIndex]['diseqc10_port']);
                $('*[id="diseqc11.0"]').val(SATList.sat_list[selSAT.selectedIndex]['diseqc11_port'] == 0 ? 'disabled' : SATList.sat_list[selSAT.selectedIndex]['diseqc11_port']);
                $('#motor').val((SATList.sat_list[selSAT.selectedIndex]['motor_position'] == 0) ? 'disabled' : SATList.sat_list[selSAT.selectedIndex]['motor_position']);
                //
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
                    //   console.log("sat->tp list selected");
                    tpListSelected();
                });
            }

            function tpListSelected(e) {
                if (tp_list_array == undefined) return;
                blind_scan_on_success = false;
                remove_disabled();
                selTP = $("#my_tpselect")[0];
                if (selTP.selectedIndex == -1) selTP.selectedIndex = 0;
                if (!first_load) localStorage['my_tpselect'] = $("#my_tpselect").val();
                mid_freq = dvbs_calc_mid_freq(tp_list_array[selTP.selectedIndex], sat_list_array[selSAT.selectedIndex], tone);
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
                set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                smart_lnb_enabled_ = get_set_3d_val(set_id) == 'auto' ? 1 : 0;
                data_ = {
                    state: 'on',
                    mode: findMode,
                    freq: mid_freq,
                    sr: sr,
                    pol: tp_list_array[selTP.selectedIndex].polarity,
                    tone: tone.enabled,
                    smart_lnb_enabled: smart_lnb_enabled_,
                    dmd: 0
                };
                str = "";
                for (key in data_) {
                    if (str != "") {
                        str += "&";
                    }
                    str += key + "=" + encodeURIComponent(data_[key]);
                }
                set_lm_db(0);
                set_carrier_offset(-99999999, dmd);
                set_cn(0);
                freq = 300;
                newfrq();
                snr_minus_lm(0, 0);
                sendComandToResiver('initSmartSNR&' + str + (dsq_msg != '' ? '&diseqc_hex=' + dsq_msg : ''), 'get', {}, function (jqXHR) {
                    setTimeout(function () {
                        //console.log('is_event_start=', is_event_start);
                        start_my_event_for_n();
                    }, 100);
                });
            }
            get_antenns(function (antenns_) {
                antenns = antenns_;
                $('#antenna').append('<option value="-1">' + resolveMLStringId('antenna_pointing_31') + '</option>');
                antenns.dish_list.forEach(function (el_, id_) {
                    $('#antenna').append('<option value="' + id_ + '">' + el_.manufacturer + '</option>');
                });
                if (localStorage['antenns'] != undefined) $('#antenna').val(parseInt(localStorage['antenns']));
                //
                index = $('#antenna').val();
                $('#antenna_name').append('<option value="-1">' + resolveMLStringId('antenna_pointing_32') + '</option>');
                if (index > -1) {
                    antenns.dish_list[index].model.forEach(function (el_, id_) {
                        $('#antenna_name').append('<option value="' + id_ + '">' + el_.name + '</option>');
                    });
                }
                if (localStorage['antenna_name'] != undefined) $('#antenna_name').val(parseInt(localStorage['antenna_name']));
                else $('#antenna_name').val(0);
                elevation_is_disable_by_value($('#antenna_name').val());
                $('#antenna_name').trigger('change');
            });
            //------------------------------------------------------------------------
            function setEvent_CFG() {
                var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                    sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                        resiverSettings_ = JSON.parse(jqXHR.responseText);
                        $.extend(true, resiverSettings, resiverSettings_);
                        // console.log(resiverSettings);
                        resiverSettings.settings.lnb_list.forEach(function (el, id) {
                            var val = el.lnb_low_freq + '/' + el.lnb_high_freq;
                            $('#frequency').append('<option value="' + val + '">' + val + '</option>');
                        });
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
                            $.extend(true, resiverSettings, resiverSettings_);
                            // console.log(resiverSettings);
                            setSatListLast();
                            sel.on('change', function (event) {
                                //    console.log("change sat->tp list selected");
                                update_3d_lnb_timer = Date.now();
                                update_3d_timeout = 1600;
                                init_3d_retry = INIT_3D_MAX;
                                satListSelected();
                            });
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
            //------------------------------------------------------------------------
            $('#indikator').on('change', function (event) {
                v = $(this).val();
                $('.channels-wrapper').children().remove();
                $('#nit_orbit_position, #nit_orbit_position_1, #nit_orbit_position_2, #nit_orbit_position_3').text('');
                snr_minus_lm(0, 0);
                if (v == '0') {
                    $('.analiz-1').show();
                    findMode = 'spectrum';
                    $('body').addClass('signal').removeClass('kachestco s-pl-s');
                }
                else if (v == '1') {
                    /*  */
                    $('.analiz-1').show();
                    findMode = 'spectrum';
                    $('body').addClass('s-pl-s').removeClass('kachestco signal');
                }
                else if (v == '2') {
                    $('.analiz-1').hide();
                    mid_freq = dvbs_calc_mid_freq(tp_list_array[selTP.selectedIndex], sat_list_array[selSAT.selectedIndex], tone);
                    sr = tp_list_array[selTP.selectedIndex].sr;
                    findMode = 'snr';
                    $('body').addClass('kachestco').removeClass('signal s-pl-s');
                }
                // console.log("mode->tp list selected");
                update_3d_lnb_timer = Date.now();
                update_3d_timeout = 1600;
                init_3d_retry = INIT_3D_MAX;
                tpListSelected();
                remove_disabled();
            });
            $('#indikator').trigger('change');
            $('.analiz-1').on('click touch', function (event) {
                blind_scan_on_success = false;
                mid_freq = dvbs_calc_mid_freq(tp_list_array[selTP.selectedIndex], sat_list_array[selSAT.selectedIndex], tone);
                sr = tp_list_array[selTP.selectedIndex].sr;
                findMode = 'blindscan';
                set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                smart_lnb_enabled_ = get_set_3d_val(set_id) == 'auto' ? 1 : 0;
                data_ = {
                    state: 'on',
                    mode: findMode,
                    freq: mid_freq,
                    sr: sr,
                    pol: tp_list_array[selTP.selectedIndex].polarity,
                    tone: tone.enabled,
                    smart_lnb_enabled: smart_lnb_enabled_
                };
                str = "";
                for (key in data_) {
                    if (str != "") {
                        str += "&";
                    }
                    str += key + "=" + encodeURIComponent(data_[key]);
                }
                sendComandToResiver('initSmartSNR&' + str + (dsq_msg != '' ? '&diseqc_hex=' + dsq_msg : ''), 'get', {}, function () {
                    start_my_event_for_n();
                    $('.analiz-1').hide();
                    $('.in_search').show();
                    $('.channels-wrapper').children().remove();
                    $('#nit_orbit_position, #nit_orbit_position_1, #nit_orbit_position_2, #nit_orbit_position_3').text('');
                });
                $('.channels-wrapper').children().remove();
                event.preventDefault();
                return false;
            });

            function set3dgr(version_3d, alfa, beta, gamma) {
                if (+gamma < 0) beta = -180 - +beta;
                // console.log('alfa', alfa, 'beta', beta, 'gamma', gamma);
                if (($('#antenna_name').val() == -1 || $('#antenna_name').val() == '-1') && (alfa != '360')) {
                    $('#antenna_smeshenie').val((elevation_var - +alfa + elevation_delta_function_calculate(version_3d, alfa, beta, gamma)).toFixed(1));
                }
                else if (($('#antenna_name').val() == -1 || $('#antenna_name').val() == '-1') && (alfa == '360')) $('#antenna_smeshenie').val('-.-');
                // console.log(version_3d, alfa, beta, gamma);
                set_last_alfa_beta_gamma(alfa, beta, gamma);
                scale_a = document.getElementById('Layer_1').width.baseVal.value / $('#Layer_1').width();
                sckew_delta = tilt_var - +beta + sckew_delta_function_calculate(version_3d, alfa, beta, gamma);
                sckew_delta_upd = sckew_delta;
                if (sckew_delta < -8) sckew_delta_upd = -8;
                if (sckew_delta > 8) sckew_delta_upd = 8;
                w_ = 0;
                w___ = $(document.getElementById('skew-wrapper-2')).width() / 16;
                w_ = Math.abs(sckew_delta_upd) * w___;
                if (sckew_delta_upd < 0) {
                    l_ = 387 + ($(document.getElementById('skew-wrapper-2')).width() / 2);
                    if (sckew_delta_upd < -1) {
                        $('.left-image').hide();
                        $('.right-image').show();
                    }
                }
                else {
                    l_ = 387 + ($(document.getElementById('skew-wrapper-2')).width() / 2) - w_;
                    if (sckew_delta_upd > 1) {
                        $('.left-image').show();
                        $('.right-image').hide();
                    }
                }
                document.getElementById('skew-bar').style.width = w_;
                document.getElementById('skew-bar').style.x = l_;
                if (sckew_delta_upd >= -1 && sckew_delta_upd <= 1) {
                    document.getElementById('skew-bar').style.fill = return_color('green');
                    $('.left-image').hide();
                    $('.right-image').hide();
                    $('.text-bg2t-1-2').show();
                    $('.text-bg2t-1-2').removeClass('hide-me');
                }
                else {
                    document.getElementById('skew-bar').style.fill = return_color('red');
                    $('.text-bg2t-1-2').hide();
                }
                /* elevation */
                if (($('#elevation-bar').attr('disable') != 'true') && ($('.dot-dot').attr('style') != "display: none;")) {
                    elevation_delta = elevation_var - +alfa - ($('#antenna_smeshenie').val()) + elevation_delta_function_calculate(version_3d, alfa, beta, gamma);
                    elevation_delta_upd = elevation_delta;
                    if (elevation_delta < -8) elevation_delta_upd = -8;
                    if (elevation_delta > 8) elevation_delta_upd = 8;
                    w_ = 0;
                    w___ = $(document.getElementById('elevation-wrapper-2')).height() / 16;
                    w_ = Math.abs(elevation_delta_upd) * w___;
                    if (elevation_delta_upd < 0) {
                        l_ = 78 + ($(document.getElementById('elevation-wrapper-2')).height() / 2) - w_;
                        if (elevation_delta_upd < -1) {
                            $('.top-image').show();
                            $('.bottom-image').hide();
                        }
                    }
                    else {
                        l_ = 78 + ($(document.getElementById('elevation-wrapper-2')).height() / 2);
                        if (elevation_delta_upd > 1) {
                            $('.top-image').hide();
                            $('.bottom-image').show();
                        }
                    }
                    document.getElementById('elevation-bar').style.height = w_;
                    document.getElementById('elevation-bar').style.y = l_;
                    if (elevation_delta_upd > -1 && elevation_delta_upd < 1) {
                        document.getElementById('elevation-bar').style.fill = return_color('green');
                        $('.top-image').hide();
                        $('.bottom-image').hide();
                        $('.text-bg2t-2-2').show();
                        $('.text-bg2t-2-2').removeClass('hide-me');
                    }
                    else {
                        document.getElementById('elevation-bar').style.fill = return_color('red');
                        $('.text-bg2t-2-2').hide();
                    }
                }
                else {
                    //console.log("block_elevation");
                    block_elevation();
                }
            }
            window.set3dgr = set3dgr;

            function block_elevation() {
                $('#elevation-line').attr('stroke', return_color('grey'));
                $('#elevation-wrapper-2').attr('stroke', return_color('grey'));
                document.getElementById('elevation-bar').style.height = 0;
                $('#elevation-bar').prop('disable', true).attr('disable', true);
                $('.text-bg2t-2-2,  .bottom-image, .top-image').addClass('hide-me');
                $('.text-bg2t-2-2, .bottom-image, .top-image').hide();
            }

            function unblock_elevation() {
                if ($('#antenna_name').val() == -1 || $('#antenna_name').val() == '-1') {
                    //console.log("unblock elevation NO!");
                    return;
                }
                $('#elevation-line').attr('stroke', return_color('black'));
                $('#elevation-wrapper-2').attr('stroke', return_color('black'));
                $('#elevation-bar').prop('disable', false).attr('disable', false);
                $('.top-image,  .bottom-image').removeClass('hide-me');
            }

            function block_skew() {
                $('#skew-line').attr('stroke', return_color('grey'));
                $('#skew-wrapper-2').attr('stroke', return_color('grey'));
                document.getElementById('skew-bar').style.width = 0;
                $('#skew-bar').prop('disable', true).attr('disable', true);
                $('.right-image, .left-image, .text-bg2t-1-2').addClass('hide-me');
                $('.right-image,.left-image, .text-bg2t-1-2').hide();
            }

            function unblock_skew() {
                if ($('.dot-dot').attr('style') == "display: none;") {
                    //console.log("unblock skew NO");
                    return;
                }
                $('#skew-line').attr('stroke', return_color('black'));
                $('#skew-wrapper-2').attr('stroke', return_color('black'));
                $('#skew-bar').prop('disable', false).attr('disable', false);
                $('.right-image, .left-image').removeClass('hide-me');
            }

            function start_my_event_for_n() {
                if (is_event_start) return;
                is_event_start = true;
                var lpg_i = 0;
                var nit_names = [],
                    nit_names_2 = {},
                    nit_datas = [],
                    nit_original_network_id, nit_stream_id;
                setTimeout(function () {
                    setEventListner(function (e) {
                        measure = JSON.parse(e.data);
                        var callibration_array = [6.7, 6.4, 6.2, 6.0, 5.6, 5.4, 5.2, 5.1, 4.9, 4.4, 4.4, 4.0, 3.9, 3.8, 3.5, 3.4, 3.4, 3.2, 3.0, 3.0, 2.7, 2.7, 2.6, 2.4, 2.5, 2.2, 2.2, 2.1, 2.0, 2.0, 1.9, 2.0, 1.9, 1.7, 1.7, 1.6, 1.6, 1.7, 1.7, 1.7, 1.6, 1.4, 1.3, 1.3, 1.5, 1.4, 1.4, 1.5, 1.3, 1.2, 1.4, 1.4, 1.4, 1.3, 1.2, 1.2, 1.5, 1.4, 1.4, 1.2, 1.2, 1.1, 1.2, 1.1, 1.2, 1.0, 1.2, 0.9, 1.2, 1.0, 1.0, 0.9, 1.2, 1.0, 0.9, 1.1, 1.0, 1.0, 1.0, 0.9, 0.8, 1.1, 0.8, 0.8, 0.8, 0.9, 0.6, 0.7, 0.7, 0.6, 0.5, 0.6, 0.5, 0.7, 0.4, 0.6, 0.4, 0.6, 0.5, 0.4, 0.5, 0.4, 0.4, 0.5, 0.4, 0.3, 0.3, 0.2, 0.3, 0.2, 0.0, 0.4, 0.2, 0.3, 0.2, 0.3, 0.2, 0.4, 0.3, 0.2, 0.3, 0.4, 0.2, 0.3, 0.3, 0.3, 0.1, 0.2, 0.2, 0.2, 0.2, 0.3, 0.2, 0.1, 0.1, 0.2, 0.2, 0.2, 0.2, 0.3, 0.1, 0.1, 0.2, 0.3, 0.2, 0.2, 0.3, 0.4, 0.3, 0.3, 0.2, 0.5, 0.4, 0.4, 0.4, 0.3, 0.4, 0.3, 0.3, 0.5, 0.4, 0.6, 0.6, 0.4, 0.4, 0.3, 0.3, 0.3, 0.4, 0.4, 0.2, 0.4, 0.3, 0.4, 0.4, 0.5, 0.3, 0.4, 0.4, 0.3, 0.4, 0.5, 0.3, 0.6, 0.5, 0.5, 0.3, 0.4, 0.3, 0.4, 0.3, 0.3, 0.3, 0.3, 0.4, 0.3, 0.3, 0.4, 0.5, 0.3, 0.3, 0.3, 0.3, 0.4, 0.2, 0.2, 0.2, 0.2, 0.4, 0.3, 0.3, 0.2, 0.3, 0.2, 0.2, 0.2, 0.2, 0.1, 0.2, 0.3, 0.2, 0.1, 0.3, 0.3, 0.2, 0.1, 0.2, 0.1, 0.0, 0.1, 0.1, 0.0, 0.1, 0.1, 0.2, 0.2, 0.2, 0.1, 0.1, 0.2, 0.2, 0.2, 0.3, 0.1, 0.1, 0.2, 0.1, 0.2, 0.3, 0.1, 0.2, 0.2, 0.0, 0.3, 0.2, 0.2, 0.2, 0.1, 0.2, 0.3, 0.1, 0.2, 0.2, 0.2, 0.2, 0.3, 0.2, 0.1, 0.2, 0.3, 0.2, 0.2, 0.3, 0.0, 0.2, 0.3, 0.3, 0.3, 0.3, 0.2, 0.2, 0.2, 0.2, 0.3, 0.5, 0.3, 0.2, 0.3, 0.0, 0.4, 0.4, 0.4, 0.4, 0.3, 0.4, 0.4, 0.3, 0.3, 0.3, 0.3, 0.4, 0.3, 0.5, 0.2, 0.4, 0.3, 0.3, 0.3, 0.4, 0.5, 0.3, 0.3, 0.5, 0.3, 0.3, 0.3, 0.2, 0.5, 0.3, 0.3, 0.3, 0.2, 0.2, 0.2, 0.2, 0.2, 0.3, 0.4, 0.3, 0.2, 0.3, 0.2, 0.3, 0.0, 0.3, 0.2, 0.3, 0.2, 0.3, 0.2, 0.2, 0.3, 0.1, 0.2, 0.1, 0.2, 0.1, 0.1, 0.2, 0.1, 0.2, 0.3, 0.2, 0.3, 0.1, 0.3, 0.3, 0.3, 0.2, 0.3, 0.3, 0.2, 0.1, 0.1, 0.2, 0.5, 0.3, 0.2, 0.3, 0.2, 0.5, 0.4, 0.5, 0.3, 0.4, 0.3, 0.3, 0.6, 0.5, 0.5, 0.5, 0.6, 0.5, 0.4, 0.5, 0.5, 0.6, 0.6, 0.7, 0.7, 0.8, 0.8, 0.7, 0.7, 0.8, 0.8, 1.0, 0.8, 0.9, 0.9, 0.8, 1.0, 0.8, 1.0, 1.1, 0.8, 1.0, 1.2, 1.1, 0.9, 1.2, 1.2, 1.1, 1.2, 1.2, 1.2, 1.3, 1.2, 1.4, 1.3, 1.3, 1.3, 1.3, 1.5, 1.5, 1.3, 1.4, 1.3, 1.5, 1.4, 1.6, 1.5, 1.5, 1.6, 1.8, 1.5, 1.5, 1.8, 1.7, 1.8, 1.8, 1.8, 1.8, 1.7, 1.8, 2.0, 2.1, 2.0, 2.1, 2.0, 2.2, 2.3, 2.4, 2.5, 2.4, 2.5, 2.6, 2.9, 2.9, 3.2, 3.3, 3.5, 3.6, 3.5, 3.7, 3.9, 4.3, 4.5, 4.5, 4.7, 5.1, 5.1, 5.4, 5.5, 5.8, 6.2, 6.5, 6.5, 6.8, 6.8]
                            //---------------------------------------------------------------
                        d3_select_val = '';
                        set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                        d3_select_val = get_set_3d_val(set_id)
                        if ((((115 - +measure.lpg / 100).toFixed(0) < 30) && d3_select_val == 'auto')) {
                            init_3d_retry = INIT_3D_MAX;
                            //console.log("block_elevation");
                            block_elevation();
                            block_skew();
                        }
                        else if ((((115 - +measure.lpg / 100).toFixed(0) >= 30) && (measure.alfa == 360.0 || parseInt(measure.version) !== 101)) && d3_select_val == 'auto') {
                            dtt = Date.now() - update_3d_lnb_timer;
                            if (dtt >= update_3d_timeout && init_3d_retry > 0) {
                                if (--init_3d_retry == 0) {
                                    //console.log("block_elevation");
                                    block_elevation();
                                    block_skew();
                                }
                                // console.log(">>>start evnt   dtt >= update_3d_timeout && init_3d_retry > 0");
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
                        else if (d3_select_val == 'off' || d3_select_val == undefined) {
                            $('#bg2t-wrapper').hide();
                            //console.log("block_elevation");
                            block_elevation();
                            $('#spectrum_only_5').addClass('hide-me');
                        }
                        else if (d3_select_val == 'auto') {
                            $('#spectrum_only_5').removeClass('hide-me');
                            init_3d_retry = INIT_3D_MAX;
                            $('#bg2t-wrapper').show();
                            //console.log('event block/unblock and show_wrapper', d3_select_val);
                            if ($('#antenna_name').val() != -1 || $('#antenna_name').val() != '-1') {
                                unblock_elevation();
                                //console.log("unblock_elevation");
                            }
                            else {
                                block_elevation();
                                //console.log("block_elevation");
                            }
                            if (measure.version != undefined) {
                                if (measure.alfa != undefined && measure.beta != undefined && measure.gamma != undefined) {
                                    if (measure.alfa == 360.0 || measure.beta == 360.0 || measure.gamma == 360.0 || measure.version == '0000' || measure.version == 0 || ($('.dot-dot').attr('style') == "display: none;")) {
                                        block_elevation();
                                        block_skew();
                                        clear_reducers();
                                        //console.log('event block both,    clr reducers');
                                    }
                                    else {
                                        unblock_elevation();
                                        unblock_skew();
                                        //console.log('event unblock both,    measure 3d');
                                        set3dgr(measure.version, measure.alfa, measure.beta, measure.gamma);
                                    }
                                }
                            }
                        }
                        var sel_1 = document.getElementById("my_tpselect");
                        if (tp_list_array != undefined && tp_list_array.length > 0) pol_1 = tp_list_array[sel_1.selectedIndex].polarity;
                        else pol_1 = 1;
                        set_voltage_and_current(measure.lnb_current, measure.lnb_voltage, pol_1, dmd);
                        set_3d_protocol(measure.version);
                        set_rssi(measure.lpg, dmd);
                        if (measure.tune_mode == 0) {
                            set_lm_db(measure.lm_snr);
                            set_cn(measure.snr);
                            if (measure.scan_status == "SCAN_WAITING_LOCK") {
                                clear_kachestvo_signala();
                                snr_minus_lm(0, 0);
                                $('.channel_provider, .channel-line').remove();
                                $('#nit_orbit_position, #nit_orbit_position_1, #nit_orbit_position_2, #nit_orbit_position_3').text('');
                                set_cn(0);
                                freq = 300;
                                newfrq();
                                set_lm_db(0);
                                set_carrier_offset(-99999999, dmd);
                            }
                            else {
                                if (measure.service_data.scan_status == "SCAN_DONE") {
                                    show_channels(measure);
                                    nit_original_network_id = measure.service_data.original_network_id;
                                    nit_stream_id = measure.service_data.stream_id;
                                    if (blind_scan_on_success) {
                                        if ($('#nit_orbit_position_1').text() == "") {
                                            text_ = blind_scan_on_success_datas.data.tp_freq.toFixed(0) + ' ' + (blind_scan_on_success_datas.data ? 'V' : 'H') + ' ' + sr;
                                            $('#nit_orbit_position_1').text(text_);
                                        }
                                    }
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
                                freq = 300 + +((+measure.lm_snr * 100).toFixed(0));
                                newfrq();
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
                                $('.channels-wrapper').children().remove();
                                $('#nit_orbit_position, #nit_orbit_position_1, #nit_orbit_position_2, #nit_orbit_position_3').text('');
                                set_lm_db(0);
                                set_carrier_offset(-99999999, dmd);
                                set_cn(0);
                                freq = 300;
                                newfrq();
                                signal_line_width(0);
                                snr_minus_lm(0, 0);
                                nit_datas = [];
                                nit_names = [];
                                nit_names_2 = {};
                            }
                        }
                        if (measure.alfa != undefined) $("#alfa_degree").html(measure.alfa.toFixed(1));
                        if (measure.beta != undefined) $("#beta_degree").html(measure.beta.toFixed(1));
                        if (measure.gamma != undefined) $("#gamma_degree").html(measure.gamma.toFixed(1));
                        if (measure.tune_mode == 3) {
                            if (measure.blind_scan_progress == 4 && measure.tp_num == 0) {
                                /* restart blind scan */
                                $('.in_search').hide();
                                $('.analiz-1').show();
                                findMode = 'spectrum';
                                // console.log("blind->tp list selected");
                                tpListSelected();
                            }
                            if (measure.blind_scan_progress == 4 && measure.tp_num > 0) {
                                if (measure.tp_num > 0) {
                                    if (selTP.length > 0) {
                                        t_ = false;
                                        findMode = 'snr';
                                        for (i = 0; i < measure.tp_num; i++) {
                                            tp_freq = dvbs_calc_tp_freq(measure.tp_list[i].rf_frequency / 1000, tp_list_array[selTP.selectedIndex], sat_list_array[selSAT.selectedIndex], tone);
                                            if (Math.abs(tp_freq - tp_list_array[selTP.selectedIndex].freq) < 4) {
                                                t_ = true;
                                                copy = $.extend(true, {}, tp_list_array[selTP.selectedIndex]);
                                                copy.freq = parseInt(tp_freq);
                                                mid_freq_ = dvbs_calc_mid_freq(copy, sat_list_array[selSAT.selectedIndex], tone);
                                                sr = parseInt(measure.tp_list[i].tp_sr);
                                                set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                                                smart_lnb_enabled_ = get_set_3d_val(set_id) == 'auto' ? 1 : 0;
                                                data_ = {
                                                    state: 'on',
                                                    mode: findMode,
                                                    freq: mid_freq_,
                                                    sr: sr,
                                                    pol: tp_list_array[selTP.selectedIndex].polarity,
                                                    tone: tone.enabled,
                                                    smart_lnb_enabled: smart_lnb_enabled_
                                                };
                                                str = "";
                                                for (key in data_) {
                                                    if (str != "") {
                                                        str += "&";
                                                    }
                                                    str += key + "=" + encodeURIComponent(data_[key]);
                                                }
                                                blind_scan_on_success = true;
                                                data_.tp_freq = tp_freq;
                                                blind_scan_on_success_datas = {
                                                    data: data_,
                                                    measure: measure
                                                };
                                                $('.in_search').hide();
                                                // console.log('send initSmartSNR');
                                                sendComandToResiver('initSmartSNR&' + str + (dsq_msg != '' ? '&diseqc_hex=' + dsq_msg : ''), 'get', {}, function () {
                                                    //start_my_event_for_n();
                                                });
                                                break;
                                            }
                                        }
                                        if (!t_) {
                                            tp_freq = dvbs_calc_tp_freq(measure.tp_list[0].rf_frequency / 1000, tp_list_array[selTP.selectedIndex], sat_list_array[selSAT.selectedIndex], tone);
                                            copy = $.extend(true, {}, tp_list_array[selTP.selectedIndex]);
                                            copy.freq = parseInt(tp_freq);
                                            mid_freq_ = dvbs_calc_mid_freq(copy, sat_list_array[selSAT.selectedIndex], tone);
                                            sr = parseInt(measure.tp_list[0].tp_sr);
                                            set_id = SATList.sat_list[selSAT.selectedIndex].sat_id;
                                            smart_lnb_enabled_ = get_set_3d_val(set_id) == 'auto' ? 1 : 0;
                                            data_ = {
                                                state: 'on',
                                                mode: findMode,
                                                freq: mid_freq_,
                                                sr: sr,
                                                pol: tp_list_array[selTP.selectedIndex].polarity,
                                                tone: tone.enabled,
                                                smart_lnb_enabled: smart_lnb_enabled_
                                            };
                                            str = "";
                                            for (key in data_) {
                                                if (str != "") {
                                                    str += "&";
                                                }
                                                str += key + "=" + encodeURIComponent(data_[key]);
                                            }
                                            blind_scan_on_success = true;
                                            data_.tp_freq = tp_freq;
                                            blind_scan_on_success_datas = {
                                                data: data_,
                                                measure: measure
                                            };
                                            $('.in_search').hide();
                                            sendComandToResiver('initSmartSNR&' + str + (dsq_msg != '' ? '&diseqc_hex=' + dsq_msg : ''), 'get', {}, function () {});
                                        }
                                        $('#indikator').val(2);
                                        $('body').addClass('kachestco').removeClass('signal s-pl-s');
                                    }
                                }
                            }
                        }
                        if (measure.tune_mode == 4 && measure.tp_num > 0) {}
                        //------------------spectrum and gain calculations ------------------------
                        let max = 0,
                            min = 1000,
                            max_c = 0,
                            min_c = 1000,
                            min_l = 1000,
                            min_r = 1000,
                            db = 0,
                            mult_spectr = 1;
                        if (measure.tune_mode == 2) {
                            if (measure.scan_progress == 255) {}
                            if (measure.scan_progress >= 100) {}
                            else {}
                        }
                        else if (measure.tune_mode == 1) {
                            fft_read_size = 512 - 32; //256-48+48;
                            var scale_k = c__.width / 480;
                            ctx.clearRect(0, 0, c__.width, c__.height);
                            ctx.strokeStyle = "red";
                            ctx.lineWidth = 1;
                            ctx.beginPath();
                            ctx['moveTo']((fft_read_size * scale_k) / 2, 0);
                            ctx['lineTo']((fft_read_size * scale_k) / 2, c__.height);
                            ctx.stroke();
                        }

                        function drawTPBandwidth() {
                            selTP = document.getElementById("my_tpselect");
                            if (selTP.length > 0) {
                                sr = tp_list_array[selTP.selectedIndex].sr / 1000 * 1.2 * 1.25;
                                ctx.fillStyle = 'rgba(0, 0, 200, 0.1)';
                                ctx.fillRect((fft_read_size * scale_k) / 2 - sr / 2 * (fft_read_size * scale_k) / 90, 0, sr * (fft_read_size * scale_k) / 90, c__.height);
                                //          delete after debug fft_read_size/90
                            }
                        }
                        //-------------------------------------------------------------------
                        function convert_to_db(raw_measure) {
                            var db;
                            db = raw_measure.spectrum_array[i] / 10 - 68 + callibration_array[i]; //;
                            db += (112 - 20 - measure.lpg / 100) //raw_measure.lpg / 100;
                            pwm_db = measure.pwm * 2750 / 128 - 1024;
                            if (pwm_db < 0) pwm_db = 0;
                            else if (pwm_db < (1900 - 1024)) pwm_db = pwm_db / 105.5;
                            else if (pwm_db < (2200 - 1024)) pwm_db = 8.3 + (pwm_db - 1900) / 1000;
                            else if (pwm_db < (2400 - 1024)) pwm_db = 8.6 + (pwm_db - 2200) / 2000;
                            else pwm_db = 8.7;
                            return db;
                        }
                        if (measure.tune_mode == 1) {
                            drawTPBandwidth();
                            let str = '';
                            for (let i = 1; i < 10; i++) {
                                ctx.strokeStyle = "#C0C0C0";
                                ctx.lineWidth = 1;
                                ctx.beginPath();
                                ctx['moveTo'](0, c__.height - i * 32);
                                ctx['lineTo'](c__.width, c__.height - i * 32);
                                ctx.stroke();
                            }
                            ctx.strokeStyle = "blue";
                            ctx.lineWidth = 2;
                            ctx.beginPath();
                            db = convert_to_db(measure);
                            ctx['moveTo'](0, c__.height - db * c__.height / 100);
                            var i = fft_read_size / 2;
                            max_c = convert_to_db(measure);
                            for (var i = ((fft_read_size - sr * fft_read_size / 90) / 2).toFixed(0); i < (fft_read_size / 2); i++) {
                                db = convert_to_db(measure);
                                if (db < min_l) min_l = db;
                            }
                            //--------------------------------------------------------------------
                            for (var i = (fft_read_size / 2); i < ((fft_read_size + sr * fft_read_size / 90) / 2).toFixed(0); i++) {
                                db = convert_to_db(measure);
                                if (db < min_r) min_r = db;
                            }
                            //--------------------------------------------------------------------
                            min_raw = 100000;
                            for (var i = 0; i < (fft_read_size); i++) {
                                db = convert_to_db(measure);
                                if (db > max) max = db;
                                if (db < min) min = db;
                                ctx['lineTo'](i * scale_k, c__.height - db * c__.height / 100);
                                ctx['moveTo'](i * scale_k, c__.height - db * c__.height / 100);
                            }
                            ctx.stroke();
                            ctx.strokeStyle = "red";
                            ctx.lineWidth = 1;
                            ctx.beginPath();
                            ctx['moveTo'](0, c__.height - max * c__.height / 100);
                            ctx['lineTo'](c__.width, c__.height - max * c__.height / 100);
                            ctx.stroke();
                            ctx.strokeStyle = "red";
                            ctx.lineWidth = 1;
                            ctx.beginPath();
                            ctx['moveTo'](0, c__.height - min * c__.height / 100);
                            ctx['lineTo'](c__.width, c__.height - min * c__.height / 100);
                            ctx.stroke();
                            measure.lpg = 112 - measure.lpg / 100
                            lpg_i += 1;
                            if (lpg_i > 600) lpg_i = 0;
                            dtx.clearRect(lpg_i, 0, 8, g__.height);
                            dtx.strokeStyle = "blue";
                            dtx.lineWidth = 2;
                            dtx.beginPath();
                            dtx['moveTo'](lpg_i - 1, 200 - (k - 20) / 90 * 200);
                            dtx['lineTo'](lpg_i, 200 - (measure.lpg - 20) / 90 * 200); // 110max 20min
                            dtx.stroke();
                            k = measure.lpg;
                            min_c = (min_l + min_r) / 2;
                            if (sr == 0) min_c = max_c;
                            if (min_c > max_c) min_c = max_c;
                            r_ = (max_c - min_c);
                            freq = 300 + +((r_ * 100).toFixed(0));
                            newfrq();
                            set_cn(r_);
                            signal_line_width(r_);
                            proc = r_.toFixed(2);
                            set_kachestvo_signala(measure.lm_snr);
                        }
                    });
                }, 500);
            }
            $('#title_header').on('click touch', function () {
                $('#finder').toggleClass('open-infos');
                setCoordinates();
                if ($('#map_frame').is(':visible')) init_map();
            });
            $('.ip_ok').on('click touch', function (event) {
                $('.active').removeClass('active');
                remove_disabled();
                setCoordinates();
                event.preventDefault();
                return false;
            });
            $('.ip_cancel').on('click touch', function (event) {
                $('.active').removeClass('active');
                remove_disabled();
                event.preventDefault();
                return false;
            });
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
        });
    })(jQuery);
}
document.addEventListener('deviceready', onDeviceReady, false);
//------------------------------------------------------------------------
