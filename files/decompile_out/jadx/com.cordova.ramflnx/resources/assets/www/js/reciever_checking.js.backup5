var path, folder, discovery_timer, discovery_send_timer, sn, filename, i, b, rs_flag, a1, a2, b2, e1, e2, d1, d2, c1, boxserial, boxname, request_ip, request_ip_, networkState, states, net_err, event_stream;
/*
var moving_size = 4,
    moving_cnr = [],
    moving_lm_cn = [],
    moving_cn = [],
    moving_lmsnr = [],
    moving_snr = [];
    */
var sound;
let database_ver_stb = "";
let model = "";
let hw_id = "";
let model_stbname = "";
const scan = 'images/search.png';
const exit = 'images/search_exit.png';
var version, xhr, evtSource, pucker, fps_monitor, xhr_timeout;
var pu = 1;
//console.log("pu =", pu);
var storage = window.localStorage;
//storage.setItem('resiser_ip', '192.168.100.127');
//storage.setItem('resiser_ip', '192.168.100.128');
//storage.setItem('resiser_ip', '192.168.100.187');
//storage.setItem('resiser_ip', '192.168.100.189');
//console.log(storage.getItem('resiser_ip'));
//---------------------------------------------------------------------------------
//storage.setItem('fps_counter', 0);
let dog = 0;
let myDate = new Date();
var millis = Date.now();
var counter = 0,
    cnt_delta, real_delay, local_counter = 0;
//------------------------------------------------------------------------
function onDeviceReady1() {
    //----------------------------------
    function beep() {
        //   var sound = "js/kick.wav";
        var my_media = new Audio(sound,
            // success callback
            function () {
                console.log("playAudio():Audio Success");
            },
            // error callback
            function (err) {
                console.log("playAudio():Audio Error: " + err);
            }).play();
    };
    window.beep = beep;
    //console.log('Running cordova-' + cordova.platformId + '@ ' + cordova.version);
    //--------------------------------------------------------
    storage.setItem('api_stb', 'false');
    if (storage.getItem('resiser_ip') != null) {
        $("status").setAttribute("class", "logmsg_red");
        $("status").style.display = "block";
        $("debug1").style.display = "none";
        $('del').style.display = "none";
        $("status").innerHTML = resolveMLStringId("start_page_36"); //'Connecting...';
        //console.log("puck++ get ver")
        get_ver();
        pucker_restart();
    }
    //================================================================================
    function puck() {
        pucker = setInterval(function () {
            pu++;
            $("status").setAttribute("class", "logmsg_red");
            $('del').style.display = "none";
            if (pu == 1) {
                $("status").innerHTML = resolveMLStringId("start_page_36"); //'Connecting...';
            }
            else {
                $("status").innerHTML = resolveMLStringId("start_page_37"); //'Not Connected';
                $("status_2").innerHTML = resolveMLStringId("start_page_40") + pu; //"Connecting Request: "
                $("status_2").style.display = "block";
                $('row_content').style.display = "none";
            }
            //console.log("puck++ get ver")
            get_ver();
        }, 2000);
        window.pucker = pucker;
    }
    //=================================================================================
    function get_ver() {
        xhr = new XMLHttpRequest();
        //console.log(xhr.readyState, "pu =", pu);
        xhr.timeout = 1700;
        xhr.open('GET', 'http://' + storage.getItem('resiser_ip') + '/public?command=version');
        xhr.send();
        xhr.onload = function () {
            if (xhr.status != 200) {
                //console.log(xhr.status + ': ' + xhr.statusText);
                pucker_restart();
            }
            else {
                version = JSON.parse(xhr.responseText)
                    //{"ret_code": "NO_ERR", "stb_name": "SR-508HD", "version": {"stb": "SR508HD 1.27 xRU 29.10.2021", "web_api": "1.17", "base_struct": "01.01.01.01.01.05", "comment": "base, status, sat, tp, pg, rpt"}, "card_inserted": "false", "channels_exist": "true", "streaming_channel": "false", "serial": "CB7FF175DC99B7FF", "events": "true", "sleep": "false"}
                    //{"ret_code": "NO_ERR", "stb_name": "SR-508HD", "version": {"stb": "SR508HD 1.27 xRU 29.10.2021", "web_api": "1.17", "base_struct": "01.01.01.01.01.05", "comment": "base, status, sat, tp, pg, rpt"}, "card_inserted": "false", "channels_exist": "true", "streaming_channel": "true", "serial": "CB7FF175DC99B7FF", "events": "false", "sleep": "false"}
                    //  console.log(version);
                model_stbname = "Model: " + version.version.stb.slice(0, 7) + "</br>" + "STB Name: " + version.stb_name;
                hw_id = version.serial;
                
                // Keep ver and box_name elements empty to prevent duplication
                // Model and STB Name are already displayed in the debug console with proper labels
                $("ver").innerHTML = "";
                $("box_name").innerHTML = "";
                $("ver").classList.remove('has-content');
                $("box_name").classList.remove('has-content');
                if (version.streaming_channel != "true" && version.ret_code != "KEY_PRESSED_ERR" && version.events != "true") {
                    //console.log("first ver check Pass");
                    xhr = new XMLHttpRequest();
                    console.log(xhr.readyState, "pu =", pu);
                    xhr.timeout = 1700;
                    xhr.open('GET', 'http://' + storage.getItem('resiser_ip') + '/public?command=version');
                    xhr.send();
                    xhr.onload = function () {
                        if (xhr.status != 200) {
                            //console.log(xhr.status + ': ' + xhr.statusText);
                            pucker_restart();
                        }
                        else {
                            version = JSON.parse(xhr.responseText)
                            if (version.streaming_channel != "true" && version.ret_code != "KEY_PRESSED_ERR" && version.events != "true") {
                                //console.log("second ver check Pass");
                                clearInterval(pucker);
                                $("status").setAttribute("class", "logmsg_green");
                                $("status_2").style.display = "none";
                                $('del').style.display = "block";
                                $('row_content').style.display = "block";
                                $("status").innerHTML = resolveMLStringId("start_page_38"); //"Connected";
                                if (checkVersion(xhr.responseText) == true && localStorage['resiser_ip'] != undefined) {
                                    setEvent_CFG();
                                }
                                else {
                                    console.log('stb model error or no ip');
                                    xhr = new XMLHttpRequest();
                                    xhr.open('GET', 'http://' + storage.getItem('resiser_ip') + '/public?command=commonEvent');
                                    xhr.send();
                                }
                                if (evtSource != undefined) {
                                    evtSource.close();
                                    console.log("old events stop. connected")
                                };
                                events_starting();
                                clearInterval(fps_monitor);
                                dog = 0;
                                console.log('fps start');
                                fps_monitor = setInterval(function () {
                                    real_delay = Date.now() - millis;
                                    cnt_delta = counter - local_counter;
                                    cnt_delta = (cnt_delta / real_delay) * 1000;
                                    cnt_delta = cnt_delta.toFixed(0);
                                    millis = Date.now();
                                    local_counter = counter;
                                    $("fps").innerHTML = counter;
                                    //console.log('fps=', counter);
                                    setFPS(counter);
                                    if (counter == 0) {
                                        $("status").setAttribute("class", "logmsg_red");
                                        $('del').style.display = "none";
                                        dog++;
                                        console.log("dog=", dog);
                                        if (dog >= 1 && $("status").innerHTML == resolveMLStringId("start_page_38")) {
                                            $("status").innerHTML = resolveMLStringId("start_page_39"); //"Connection not stable";
                                            pu = 0;
                                        }
                                        if (dog >= 8) {
                                            //console.log("dog restart");
                                            pucker_restart();
                                        }
                                    }
                                    else {
                                        if ($("status").innerHTML == resolveMLStringId("start_page_39")) {
                                            $("status").setAttribute("class", "logmsg_green");
                                            $('del').style.display = "block";
                                            $("status").innerHTML = resolveMLStringId("start_page_38"); //"Connected";
                                        }
                                        dog = 0;
                                    }
                                    counter = 0;
                                }, 1000);
                            }
                            else {
                                //console.log("second ver check Fail");
                                get_ver_again();
                            }
                        };
                    };
                    xhr.onerror = function () {
                        //console.log("http err");
                        pucker_restart()
                    };
                }
                else {
                    //console.log("get ver again")
                    get_ver_again();
                };
            };
        }
        xhr.onerror = function () {
            //console.log("http err");
            pucker_restart()
        };
    };
    //---------------------------------------------------------------------
    function events_starting() {
        //console.log("events start")
        evtSource = new EventSource('http://' + storage.getItem('resiser_ip') + '/public?command=startEvents');
        evtSource.onerror = function (e) {
            if (this.readyState == EventSource.CONNECTING) {
                //console.log(`Reconnecting (readyState=${this.readyState})...`);
            }
            else {
                //console.log("Error has occured. ");
                //   $("finder").style.display = "none";
                //   $("debug").style.display = "none";
                //
                //  document.getElementById("finder_mode").style.display = "inline";
            }
        };
        evtSource.addEventListener('update', events_parser);
    }
    window.events_starting = events_starting;
    //=====================================================================
    function events_parser(e) {
        //  {"status_code": "SYS_NOT_STARTED_ERR"}
        //  {"ret_code": "ONE_CLIENT_ALLOWED_ERR"}
        //  {"ret_code": "STB_BUSY_ERR"}
        //  {"ret_code": "STREAMING_ERR"}
        //  {"smartcard_info_progress": 2, "tune_mode": 5, "smartcard_info": {"serial": "", "version": "00", "name": "CONAX"}, "entitle_info": [ ]}
        //  {"lock": 0, "mode": 0, "tune_mode": 0, "carrier_offset": 65535, "lpg": 7027, "snr": 0.0, "lm_snr": 0.0, "alfa": -8.7, "beta": -47.6, "gamma": 42.4, "version": "0101","lnb3d_voltage": 15785, "lnb_current": 138, "lnb_voltage": 18287, "psu_voltage": 11740, "scan_status": "SCAN_WAITING_LOCK"}
        //  {"pwm": 73, "tune_mode": 1, "lpg": 7017, "alfa": -8.6, "beta": -47.6, "gamma": 42.4, "version": "0101","lnb3d_voltage": 15785, "lnb_current": 138, "lnb_voltage": 18287, "psu_voltage": 11740, "spectrum_array": [ 838,839,840,842,844,845,847,849,852,855,857,858,859,862,864,865,867,867,869,869,870,870,871,872,873,873,873,873,875,876,875,878,879,880,879,878,879,877,877,878,878,879,879,879,878,878,878,878,878,877,879,880,881,880,881,881,880,880,878,881,881,882,882,881,882,880,880,880,880,881,879,880,879,879,880,880,882,882,883,883,883,882,881,882,882,881,882,882,883,883,881,881,881,881,880,880,882,883,882,882,884,883,882,883,883,883,883,883,883,882,881,881,879,878,878,880,881,880,881,882,883,881,881,881,879,879,878,878,877,879,880,880,878,879,880,879,878,879,879,877,876,876,874,873,873,873,872,872,874,874,873,875,877,876,875,875,876,875,873,874,874,873,872,872,872,872,871,872,875,873,873,872,872,873,870,870,869,869,870,869,869,868,868,867,865,866,865,866,866,867,868,868,869,869,867,866,865,864,864,864,865,865,867,867,866,866,866,865,864,863,863,862,862,862,862,862,862,864,865,864,865,866,866,863,864,863,863,864,864,865,863,864,865,864,864,864,864,862,862,861,861,860,861,861,860,861,862,862,862,863,863,863,863,864,864,863,862,861,859,858,858,858,858,858,861,860,861,861,860,861,861,860,860,859,861,858,857,856,857,858,858,859,858,859,858,858,857,858,858,857,858,858,858,857,855,857,854,854,853,852,854,855,856,856,857,857,857,854,855,854,853,854,854,857,856,857,857,858,858,858,857,858,859,857,856,855,856,856,857,858,860,860,861,860,860,861,861,860,860,862,862,861,860,859,860,859,859,859,860,861,860,860,860,862,861,860,861,861,860,859,858,860,860,859,859,858,858,858,857,858,858,860,861,861,861,861,861,862,860,860,858,860,858,857,858,859,860,858,858,859,858,858,857,858,858,856,854,854,854,853,854,856,858,858,857,857,856,855,854,853,853,854,853,853,852,853,854,853,854,855,855,855,855,856,855,856,856,856,855,855,855,854,855,855,855,857,857,856,856,856,855,854,854,855,854,856,856,855,855,853,855,853,853,853,852,853,852,852,852,851,852,852,850,849,848,847,843,840,838,836,833,832,831,830,829,827,827,823,822,821 ]}
        event_stream = e.data
        window.measure = event_stream;
        //     console.log(counter);
        eventListnerFunction.forEach(function (el, id) {
            el({
                data: event_stream
            });
        });
        measure = JSON.parse(e.data);
        //console.log(e.data);
        //---------status check--------------------------------------------
        //console.log("ret_code", measure.ret_code);
        if (measure.status_code == "SYS_NOT_STARTED_ERR") {
            //    $("finder").style.display = "none";
            //    $("debug").style.display = "none";
            //$("status").setAttribute("class", "logmsg_green");
            //$("debug").style.display = "block";
            //$("status").innerHTML = "Connected";
            //    getSatList();
            console.log("SYS_NOT_STARTED_ERR");
            //setEvent_CFG();
            //pu = 0;
            //evtSource.close();
            //setTimeout(get_ver, 1000);
        }
        if (measure.ret_code != null) {
            //   $("finder").style.display = "none";
            //   $("debug").style.display = "none";
            //console.log('measure.ret_code != null --- BUSY')
            $("status").setAttribute("class", "logmsg_red");
            $('del').style.display = "none";
            if (measure.ret_code == "KEY_PRESSED_ERR") $("status").innerHTML = resolveMLStringId("start_page_41");
            if (measure.ret_code == "ONE_CLIENT_ALLOWED_ERR") $("status").innerHTML = resolveMLStringId("start_page_44");
            if (measure.ret_code == "STREAMING_ERR") $("status").innerHTML = "IPTV Error";
            if (measure.ret_code == "STB_BUSY_ERR") $("status").innerHTML = "STB Error";
            if (measure.ret_code == "STREAMING_ERR") $("status").innerHTML = resolveMLStringId("start_page_43");
            pu = 0;
            evtSource.close();
            setTimeout(get_ver, 2000);
        }
        // ------  stb messages FPS  calculations -------------------------
        //   gain += measure.lpg;
        if (measure.status_code != "SYS_NOT_STARTED_ERR") counter++;
        //console.log("fps", counter);
    }
    window.events_parser = events_parser;
    //------------------------------------------------------------------------------------
    function pucker_restart() {
        clearInterval(pucker);
        if (storage.getItem('resiser_ip') == null) {
            $('del').style.display = "none";
            clearInterval(fps_monitor);
        }
        else {
            //   $("finder").style.display = "none";
            //   $("debug").style.display = "none";
            $("ver").innerHTML = "";
            $("box_name").innerHTML = "";
            $("ver").classList.remove('has-content');
            $("box_name").classList.remove('has-content');
            if (evtSource != undefined) {
                evtSource.close();
                console.log("events stop");
            };
            dog = 0;
            puck();
        }
    }
    //------------------------------------------------------------------------------------
    function get_ver_again() {
        clearInterval(pucker);
        //  $("finder").style.display = "none";
        //  $("debug").style.display = "none";
        $("status").setAttribute("class", "logmsg_red");
        $('del').style.display = "none";
        //console.log("iptv:" + version.streaming_channel, "app:" + version.events, "tv:" + version.ret_code);
        if (version.events == "true") $("status").innerHTML = resolveMLStringId("start_page_44");
        if (version.ret_code == "KEY_PRESSED_ERR") $("status").innerHTML = resolveMLStringId("start_page_41");
        if (version.streaming_channel == "true") $("status").innerHTML = resolveMLStringId("start_page_43");
        pu = 0;
        counter++;
        setTimeout(get_ver, 2000);
    }
    //------------------------------------------------------------------------------------
    function $(z) {
        return document.getElementById(z);
    }
}
//-----------------------------------------------------------------------------------
//console.log(antenns, global_settings_limits);
//-----------------------------------------------------------------------------------
function deep_value(obj, path, no_split_dot) {
    if (path.indexOf('.') == -1 || no_split_dot) return obj[path];
    for (var i = 0, path = path.split('.'), len = path.length; i < len; i++) {
        obj = obj[path[i]];
    }
    return obj;
}
//-----------------------------------------------------------------------------------
function deep_value_set(obj, path, val, value_type) {
    if (value_type == "boolean") {
        if (val == 1) val = "true";
        else val = "false";
    }
    var i;
    path = path.split('.');
    for (i = 0; i < path.length - 1; i++) obj = obj[path[i]];
    obj[path[i]] = val;
}
//-----------------------------------------------------------------------------------
function swap(arr, a, b) {
    arr[a] = arr.splice(b, 1, arr[a])[0];
    t = arr[b].default_order;
    arr[b].default_order = arr[a].default_order;
    arr[a].default_order = t;
}
//-----------------------------------------------------------------------------------
function toUnicode(theString) {
    var unicodeString = '';
    for (var i = 0; i < theString.length; i++) {
        var theUnicode = theString.charCodeAt(i).toString(16).toUpperCase();
        while (theUnicode.length < 4) {
            theUnicode = '0' + theUnicode;
        }
        theUnicode = '\\u' + theUnicode;
        unicodeString += theUnicode;
    }
    return unicodeString;
}
//------------------------------------------------------------------------------------
function return_color(color) {
    c = '';
    switch (color) {
    case 'green':
        c = '#37B449';
        break;
    case 'red':
        c = '#D24A43';
        break;
    case 'grey':
        c = '#878787';
        break;
    case 'black':
        c = '#000000';
        break;
    }
    return c;
}

function return_green_color() {
    return return_color('green');
}

function return_red_color() {
    return return_color('red');
}

function return_grey_color() {
    return return_color('grey');
}
//=================================================================================
function init_form(window_el_name, settingsObject) {
    for (key in window[window_el_name].schema) {
        val = deep_value(settingsObject, window[window_el_name].schema[key].json_path);
        if ($('*[name="' + key + '"]').parent().hasClass('hide-on-load')) $('*[name="' + key + '"]').parent().show(200).delay(200).removeClass('hide-on-load');
        $('*[name="' + key + '"]').val(val);
        window[window_el_name].schema[key].default = val;
    }
    remove_disabled();
    if (!jQuery('#finder').is(':visible')) {
        jQuery('#finder').slideDown(200);
    }
}
//=================================================================================
function object_to_json(o) {
    json = JSON.stringify(o);
    return json.replace(/\\\\/g, '\\');
}
//=================================================================================
function to_json_for_reciever(window_el_name, settingsObject) {
    o = {};
    o[window_el_name] = settingsObject[window_el_name];
    return object_to_json(o);
}
//=================================================================================
function form_data_to_submit(window_el_name, settingsObject, schema_name) {
    if (schema_name == undefined) schema_name = window_el_name;
    if (window[schema_name] != undefined) {
        for (key in window[schema_name].schema) {
            value = $('*[name="' + key + '"]').val();
            if (value != undefined) {
                if (window[schema_name].schema[key].type == 'int') value = parseInt(value);
                deep_value_set(settingsObject, window[schema_name].schema[key].json_path, value, window[schema_name].schema[key].type);
            }
        }
    }
    json = to_json_for_reciever(window_el_name, settingsObject);
    return json;
}
//=============================================================================
function url_to_resiver() {
    resiver_url = "http://" + localStorage['resiser_ip'] + "/";
    return resiver_url;
}
//=============================================================================
function url_to_command(comand) {
    resiver_url = url_to_resiver() + "public?command=";
    return resiver_url + '' + comand;
}
var last_event_datas = undefined;
//=============================================================================
function send_last_event_command() {
    if (last_event_datas != undefined) {
        console.log('send last_event_datas:', last_event_datas);
        $.ajax(last_event_datas);
    }
}
//================================================================================
function sendComandToResiver(comand, ajaxType, data, onComplete, timeout) {
    resiver_url_ = url_to_command(comand);
    var is_event_link = false;
    events_link_patterns = [
    'smartcardInfo'
    , 'initSmartSNR'
  , ];
    events_link_patterns.forEach(function (el, id) {
        if (resiver_url_.indexOf(el) > -1) is_event_link = true;
    });
    if (timeout == undefined) timeout = 5000;
    if (onComplete == undefined) onComplete = function (jqXHR, textStatus) {
        if (textStatus == 'success') {
            resp = JSON.parse(jqXHR.responseText);
            if (resp.ret_code == 'NO_ERR') {
                setBackgroundColorToActive('#3aaa35');
            }
            else {
                setBackgroundColorToActive('#e30613');
            }
        }
        else {
            go_to_connect_page();
        }
    };
    $.ajax({
        url: resiver_url_,
        method: ajaxType.toLocaleUpperCase(),
        data: data,
        timeout: timeout,
        complete: onComplete
    });
    if (is_event_link) {
        last_event_datas = {
            url: resiver_url_,
            method: ajaxType.toLocaleUpperCase(),
            data: data,
            timeout: timeout,
            complete: onComplete
        };
    }
    setBackgroundColorToActive('#f9b233');
}
window.sendComandToResiver = sendComandToResiver;
//=======================================================================================
function sendAjaxToResiverCustomUrl(url, ajaxType, data, onComplete, timeout) {
    var is_event_link = false;
    events_link_patterns = [
    'smartcardInfo'
    , 'initSmartSNR'
  , ];
    events_link_patterns.forEach(function (el, id) {
        if (url.indexOf(el) > -1) is_event_link = true;
    });
    if (timeout == undefined) timeout = 5000;
    if (onComplete == undefined) onComplete = function (jqXHR, textStatus) {
        if (textStatus == 'success') {
            resp = JSON.parse(jqXHR.responseText);
            if (resp.ret_code == 'NO_ERR') {
                setBackgroundColorToActive('#3aaa35');
            }
            else {
                setBackgroundColorToActive('#e30613');
            }
        }
        else {
            go_to_connect_page();
        }
    };
    //--------------------------------------------------------------------
    $.ajax({
        url: url,
        method: ajaxType.toLocaleUpperCase(),
        data: data,
        timeout: timeout,
        complete: onComplete
    });
    if (is_event_link) {
        last_event_datas = {
            url: url,
            method: ajaxType.toLocaleUpperCase(),
            data: data,
            timeout: timeout,
            complete: onComplete
        };
    }
}
//============================================================================================
function sendUpdateConfigComandToResiver(data, callback) {
    if (callback != undefined) sendComandToResiver('updateConfig', 'post', data, callback);
    else sendComandToResiver('updateConfig', 'post', data, function (jqXHR, textStatus) {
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
            console.log('sendUpdateConfigComandToResiver(data, callback)');
            go_to_connect_page();
        }
    });
}
//=====================================================================================
function sendUpdateConfigComandToResiverWithUpdateProgress(data, progressFunciton, callback) {
    if (callback == undefined) callback = function (jqXHR, textStatus) {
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
            go_to_connect_page();
        }
    };
    // var formData = new FormData();
    // formData.append();
    xhr = new XMLHttpRequest();
    xhr.onreadystatechange = state => {
        // console.log(xhr.status);
    };
    xhr.open("POST", url_to_command('updateConfig'), true);
    xhr.upload.onprogress = progressFunciton;
    xhr.onload = callback;
    xhr.send(data);
}
//========================================================================================
var boxname;

function go_to_connect_page() {
    //console.log('go_to_connect_page()');
    if ((localStorage['resiser_ip'] != undefined) && (boxname != undefined)) {
        console.log(localStorage['resiser_ip']);
        location.href = 'index.html';
    }
}

function check_resiver_ip() {
    // console.log('check_resiver_ip()');
    if (localStorage['resiser_ip'] == undefined && localStorage['resiser_ip']) go_to_connect_page();
}
check_resiver_ip();
//====================================================================================
function send_ajax_again() {
    console.log('send_ajax_again/cmd get version');
    if (localStorage['resiser_ip'] != undefined) {
        check_resiver_ip();
        $.ajax({
            url: 'http://' + localStorage['resiser_ip'] + '/public?command=version',
            method: 'get',
            timeout: 1000,
            complete: function (jqXHR, textStatus) {
                if (textStatus == 'success') {
                    $('body').addClass('ip-checked-success');
                }
                else {
                    go_to_connect_page();
                }
            }
        });
    }
}
//send_ajax_again();
//=====================================================================================
var set_color_array = [];
var isColorSetStarted = false;

function setColor() {
    if (isColorSetStarted) return;
    if (set_color_array.length > 0) {
        isColorSetStarted = true;
        e = set_color_array.shift();
        jQuery(e.el).css('background-color', e.color);
        setTimeout(function () {
            isColorSetStarted = false;
            setColor();
        }, e.timeout);
    }
    else {
        isColorSetStarted = false;
    }
}

function remove_disabled() {
    $('input, select').each(function (id, el) {
        if ($(el).hasClass('disabled-default')) return;
        $(el).removeClass('disabled-active');
        $(el).prop('disabled', false).attr('disabled', false);
    });
    $('body').addClass('ip-checked-success');
}
window.remove_disabled = remove_disabled;
var last_background_color;
var is_debug = false;
if (localStorage['is_debug'] != undefined) is_debug = (localStorage['is_debug'] == 'true');
if (localStorage['disabled-black-color'] != undefined && localStorage['disabled-black-color'] == 'true') $('body').addClass('disabled-black-color');

function setBackgroundColorToActive(color) {
    if (!is_debug) return;
    el_ = jQuery('.active');
    if (color == '#f9b233') {
        last_background_color = el_.css('background-color');
        set_color_array.push({
            el: el_,
            color: color,
            timeout: 500
        });
    }
    else {
        set_color_array.push({
            el: el_,
            color: color,
            timeout: 500
        });
    }
    if (color != '#f9b233') {
        set_color_array.push({
            el: el_,
            color: '',
            timeout: 500
        })
    }
    setColor();
}

function blurAll() {
    return;
}
let event_stop = false; //true;//
//=========================================================================================
var postData;
var lastPostTime;
var eventsTabs;
var portsTabs;
var first_start = true;
var event_start = false;
//var evtSource;
var eventTimerId = 0;
var links = {};
var tabsUrls = {};
var debug = false;
var times = {};
var activeTabId = 0;
var activeTabs = [];
/*var counter = 0,
    cnt_delta, real_delay, local_counter = 0;
var millis = Date.now();
localStorage['fps_counter'] = 0;
//=====================================================================
var eventTimerId = setInterval(function () {
    real_delay = Date.now() - millis;
    cnt_delta = counter - local_counter;
    cnt_delta = (cnt_delta / real_delay) * 1000;
    cnt_delta = cnt_delta.toFixed(0);
    millis = Date.now();
    local_counter = counter;
    storage.setItem('fps_counter', counter) //cnt_delta;
    counter = 0;
}, 1000);*/
//=====================================================================================
/*
function start_event_list(url) {
    console.log('start_event_list/ res.chck');
    console.log(localStorage['resiser_ip']);
    console.log(url);
    if (localStorage['resiser_ip'] != undefined) {
        console.log(localStorage['resiser_ip']);
        if (url == undefined) {
            url = 'http://' + localStorage['resiser_ip'] + '/public?command=startEvents';
            console.log("command=startEvents", url);
        }
        if (event_start) return false;
        event_start = true;
        if (first_start) {
            jQuery.ajax({
                url: 'http://' + localStorage['resiser_ip'] + '/public?command=commonEvent',
                method: 'get',
                timeout: 1000,
                complete: function (jqXHR, textStatus) {}
            });
            first_start = false;
            console.log("command=commonEvent");
        }
        evtSource = new EventSource(url);
        evtSource.onerror = function (e) {
            if (eventsTabs == 0) {
                stop_event();
                return;
            }
            if (evtSource.readyState == EventSource.CONNECTING) {
                console.log("Reconnecting... evtSource.readyState", evtSource.readyState);
            }
            else {
                console.log("Error has occured. ");
                event_start = false;
                clearInterval(eventTimerId);
                setTimeout(start_event_list, 500);
            }
        };
        evtSource.addEventListener('update', function (e) {
            counter++;
            event_stream = e.data
                // console.log(JSON.parse(event_stream).status_code, event_stream);
            window.measure = event_stream;
            //     console.log(counter);
            eventListnerFunction.forEach(function (el, id) {
                el({
                    data: event_stream
                });
            });
        });
        eventTimerId_1 = setInterval(function () {
            real_delay = Date.now() - millis;
            cnt_delta = counter - local_counter;
            cnt_delta = (cnt_delta / real_delay) * 1000;
            cnt_delta = cnt_delta.toFixed(0);
            millis = Date.now();
            local_counter = counter;
            localStorage['fps_counter'] = counter; //cnt_delta;
            counter = 0;
        }, 1000);
    }
}
//-----------------------------------------------------------------------------
window.start_event_list = start_event_list;
*/
function stop_event() {
    console.log('stop events from page');
    if (evtSource != undefined && evtSource.close != undefined) {
        evtSource.close();
    }
    event_start = false;
    clearInterval(fps_monitor);
    counter = 0;
    //    localStorage['fps_counter'] = 0;
}
/*
function stop_event(callback) {
    chrome.runtime.sendMessage({
        req: "stop_event"
    });
    if (callback == undefined) callback = function () {};
    setTimeout(callback, 200);
}*/
//-------------------------------------------------------------------
jQuery.fn.animateRotate = function (start, angle, duration, complete) {
    return this.each(function () {
        var $elem = jQuery(this);
        jQuery({
            deg: start
        }).animate({
            deg: angle
        }, {
            duration: duration,
            easing: 'linear',
            step: function (now) {
                $elem.css({
                    transform: 'rotate(' + now + 'deg)'
                });
            },
            complete: complete || jQuery.noop
        });
    });
};
jQuery.fn.disable = function (disabled) {
    if (disabled == undefined) disabled = true;
    return this.each(function () {
        var $elem = jQuery(this);
        if (disabled) $elem.addClass('disabled');
        else $elem.removeClass('disabled');
        $elem.prop('disabled', disabled).attr('disabled', disabled);
    });
};
jQuery.fn.disable_default = function (disabled) {
    if (disabled == undefined) disabled = true;
    return this.each(function () {
        var $elem = jQuery(this);
        if (disabled) $elem.addClass('disabled-default');
        else $elem.removeClass('disabled-default');
        $elem.prop('disabled', disabled).attr('disabled', disabled);
    });
};
//-----------------------------------------------------------------
function clear_kachestvo_signala() {
    set_kachestvo_signala(0);
}

function dvbs_detect_lnb_freq(freq) {
    var DVBS_KU_BAND_MIN_MHZ = 8600,
        DVBS_KU_BAND_MAX_MHZ = 11800,
        DVBS_C_BAND_MIN_MHZ = 4650,
        DVBS_C_BAND_MAX_MHZ = 6350;
    var KU_BAND = 0,
        C_BAND = 1;
    if (freq > DVBS_KU_BAND_MIN_MHZ && freq < DVBS_KU_BAND_MAX_MHZ) {
        return KU_BAND;
    }
    if (freq > DVBS_C_BAND_MIN_MHZ && freq < DVBS_C_BAND_MAX_MHZ) {
        return C_BAND;
    }
    return 0;
}

function dvbs_calc_mid_freq(tp, sat, tone) {
    var DVBS_LNB_STANDARD = 0,
        DVBS_LNB_USER = 1,
        DVBS_LNB_UNIVERSAL = 2;
    var UNS_LOW_LIMIT = 11700;
    var KU_BAND = 0,
        C_BAND = 1;
    var mid_freq = 0;
    var polarity = 0;
    var k22 = 0;
    var temp = 0;
    mid_freq = tp.freq;
    polarity = tp.polarity;
    if (DVBS_LNB_STANDARD == sat.lnb_type) {
        if (C_BAND == dvbs_detect_lnb_freq(sat.lnb_low_freq)) {
            temp = sat.lnb_low_freq - tp.freq;
        }
        else {
            temp = tp.freq - sat.lnb_low_freq;
        }
    }
    else if (DVBS_LNB_USER == sat.lnb_type) {
        if (0 == tp.polarity) {
            temp = sat.lnb_low_freq - tp.freq;
        }
        else if (tp.polarity == 1) {
            temp = sat.lnb_high_freq - tp.freq;
        }
    }
    else if (DVBS_LNB_UNIVERSAL == sat.lnb_type) {
        k22 = (tp.freq > UNS_LOW_LIMIT) ? 1 : 0;
        tone.enabled = k22;
        if (0 == k22) {
            temp = tp.freq - sat.lnb_low_freq;
        }
        else if (1 == k22) {
            temp = tp.freq - sat.lnb_high_freq;
        }
    }
    return temp;
}

function dvbs_calc_tp_freq(rf, tp, sat, tone) {
    var DVBS_LNB_STANDARD = 0,
        DVBS_LNB_USER = 1,
        DVBS_LNB_UNIVERSAL = 2;
    var UNS_LOW_LIMIT = 11700;
    var KU_BAND = 0,
        C_BAND = 1;
    var rf_freq = 0;
    var polarity = 0;
    var k22 = 0;
    var temp = 0;
    polarity = tp.polarity;
    if (DVBS_LNB_STANDARD == sat.lnb_type) {
        if (C_BAND == dvbs_detect_lnb_freq(sat.lnb_low_freq)) {
            temp = sat.lnb_low_freq - rf;
        }
        else {
            temp = rf + sat.lnb_low_freq;
        }
    }
    else if (DVBS_LNB_USER == sat.lnb_type) {
        if (0 == tp.polarity) {
            temp = sat.lnb_low_freq - rf;
        }
        else if (tp.polarity == 1) {
            temp = sat.lnb_high_freq - rf;
        }
    }
    else if (DVBS_LNB_UNIVERSAL == sat.lnb_type) {
        k22 = (tp.freq > UNS_LOW_LIMIT) ? 1 : 0;
        tone.enabled = k22;
        if (0 == k22) {
            temp = rf + sat.lnb_low_freq;
        }
        else if (1 == k22) {
            temp = rf + sat.lnb_high_freq;
        }
    }
    return temp;
}

function set_kachestvo_signala(signal_db) {
    proc_group = 0;
    if (signal_db < global_settings_limits.limits.signal.quality.red) proc_group = 0;
    if (signal_db >= global_settings_limits.limits.signal.quality.yellow_1 && signal_db < global_settings_limits.limits.signal.quality.yellow_2) proc_group = 1;
    if (signal_db >= global_settings_limits.limits.signal.quality.green) proc_group = 2;
    proc_text = {
        0: {
            text: resolveMLStringId('js_signal_bad'),
            class_to_el: 'bad'
        },
        1: {
            text: resolveMLStringId('js_signal_good'),
            class_to_el: 'good'
        },
        2: {
            text: resolveMLStringId('js_signal_fine'),
            class_to_el: 'very_good'
        }
    };
    $('#quality').text(proc_text[proc_group].text).removeClass('bad').removeClass('good').removeClass('very_good').addClass(proc_text[proc_group].class_to_el);
}

function __stb_porting_get_lnb_type(lnb_low, lnb_high, is_unicable) {
    var lnbtype;
    if (lnb_low == lnb_high) {
        lnbtype = 0;
    }
    else if (is_unicable > 0 || (lnb_low == 9750 && lnb_high == 10600)) {
        lnbtype = 2;
    }
    else {
        lnbtype = 1;
    }
    return lnbtype;
}
(function ($) {
    $(function () {
        $('input, select').each(function (id, el) {
            if ($(el).prop('disabled')) {
                $(el).addClass('disabled-default');
            }
        });
        $('select').on('change', function (event) {
            $('input, select').each(function (id, el) {
                if ($(el).hasClass('disabled-default')) return;
                if (event.target == el) {
                    $(el).addClass('disabled-active');
                }
                $(el).prop('disabled', true).attr('disabled', true);
            });
            $('body').removeClass('ip-checked-success');
        });
        $('input').on('focusin', function (event) {
            if ($(this).prop('readonly')) return;
            $('input, select').each(function (id, el) {
                if ($(el).hasClass('disabled-default')) return;
                if (event.target == el) {
                    return;
                }
                $(el).prop('disabled', true).attr('disabled', true);
            });
            $('body').removeClass('ip-checked-success');
        });
        // Global variable to control console logging
        window.consoleLoggingEnabled = false;
        
        // Store original console.log function
        window.originalConsoleLog = console.log;
        
        // Override console.log to respect the logging state
        console.log = function() {
            if (window.consoleLoggingEnabled) {
                window.originalConsoleLog.apply(console, arguments);
            }
        };
        
        $('#debug').on('click touch', function (event) {
            if ($('#debug').hasClass('disabled')) {
                event.preventDefault();
                return false;
            }
            $('#debug').addClass('disabled');
            if ($('#debug').hasClass('open')) { //свернуть
                $('#debug').removeClass('open').animateRotate(360, 270, 330, function () {
                    $('#debug').removeClass('disabled').parent().removeClass('debug-open');
                    // Disable console logging when closing
                    window.consoleLoggingEnabled = false;
                    // Hide copy button and progress bar
                    $('#copy-debug-btn').hide();
                    $('#scan-progress').hide();
                });
            }
            else { //развернуть
                $('#debug').animateRotate(270, 360, 330, function () {
                    $('#debug').addClass('open').removeClass('disabled');
                    // Enable console logging when opening
                    window.consoleLoggingEnabled = true;
                    // Show copy button
                    $('#copy-debug-btn').show();
                }).parent().addClass('debug-open');
            }
        });
        
        // Copy debug content functionality
        $('#copy-debug-btn').on('click', function() {
            const debugContent = document.getElementById('debug1').innerText;
            if (navigator.clipboard && window.isSecureContext) {
                navigator.clipboard.writeText(debugContent).then(function() {
                    // Show feedback
                    const btn = $(this);
                    const originalText = btn.text();
                    btn.text('Copied!');
                    setTimeout(() => {
                        btn.text(originalText);
                    }, 2000);
                }.bind(this));
            } else {
                // Fallback for older browsers
                const textArea = document.createElement('textarea');
                textArea.value = debugContent;
                document.body.appendChild(textArea);
                textArea.select();
                document.execCommand('copy');
                document.body.removeChild(textArea);
                
                // Show feedback
                const btn = $(this);
                const originalText = btn.text();
                btn.text('Copied!');
                setTimeout(() => {
                    btn.text(originalText);
                }, 2000);
            }
        });
        //==========================================================================
        var manifestData = ["1", "17", "1", "4363"]; //chrome.runtime.getManifest();
        var json_version_data = undefined;
        var json_version_data_stb = undefined;
        //
        //
        localStorage['web_api_version'] = JSON.stringify({
            "status": "init",
            "value": '1.17',
            "message": ""
        });
        localStorage['stb_version'] = JSON.stringify(
                [{
                "status": "init",
                "value": '1.27',
                "model": "SR508HD"
            }, {
                "status": "init",
                "value": '1.28',
                "model": "SR525HD"
            }]);
        //console.log(JSON.parse(localStorage['stb_version'])[0]);
        //console.log(JSON.parse(localStorage['stb_version'])[1]);
        function extention_get_web_api_ver() {
            //s = manifestData.version.split('.');
            s = ["1", "17", "1", "4363"];
            //      console.log(s);
            return s[0] + '.' + s[1];
        }
        //    console.log((localStorage['web_api_version']));
        //    console.log(JSON.parse(localStorage['web_api_version']));
        //-----------------check api version for update----------------------------------------
        function IsJsonString(str) {
            try {
                JSON.parse(str);
            }
            catch (e) {
                return false;
            }
            return true;
        }

        function checkVersion(json) {
            console.log('check version');
            // console.log(json);
            // console.log(JSON.parse(json));
            if (!IsJsonString(json)) {
                return false;
            }
            j = JSON.parse(json);
            //console.log("get model:", j.version.stb.slice(0, 7),"database_ver:",j.version.base_struct);
            if (j.version.stb) {
                model = j.version.stb.slice(0, 7);
                database_ver_stb = j.version.base_struct;
            }
            $('.update-div').hide();
            if (json_version_data == undefined) {
                console.log('api verion undefined');
                json_version_data = JSON.parse(localStorage['web_api_version']);
                //console.log(JSON.parse(localStorage['web_api_version']));
            }
            if (json_version_data_stb == undefined) {
                console.log('stb api version undefined');
                if (model == "SR508HD") {
                    json_version_data_stb = JSON.parse(localStorage['stb_version'])[0];
                    //console.log(JSON.parse(localStorage['stb_version'])[0]);
                }
                else if (model == "SR525HD") {
                    json_version_data_stb = JSON.parse(localStorage['stb_version'])[1];
                    //console.log(JSON.parse(localStorage['stb_version'])[1]);
                }
            }
            //console.log(json_version_data, json_version_data_stb);
            $('.stb-update').hide();
            extention_get_web_api_ver_val = extention_get_web_api_ver();
            if (j.stb_name != undefined) {
                $('.box-name').show();
                boxname = j.stb_name;
                console.log('stb name', boxname);
                $('.box-name-value').text(j.stb_name);
            }
            // console.log(json_version_data, json_version_data.status, json_version_data_stb, json_version_data_stb.status);
            if (!json_version_data || json_version_data.status == 'not_init' || !json_version_data_stb || json_version_data_stb.status == 'not_init') {
                console.log("versions are not inited, goto ip ok auto-click");
                boxname = undefined;
                json_version_data_stb = undefined;
                json_version_data = undefined;
                setTimeout(function () {
                    $('.ip_ok').trigger('click');
                }, 500);
                return false;
            }
            //console.log(json_version_data.value, extention_get_web_api_ver_val);
            //console.log(json_version_data.value, j.version.web_api);
            if (json_version_data.value == "") // JS
            {
                console.log("json box api version is empty");
                $('.update-div').children().hide().parent().find('.error-1').show();
                $('.button.cancel, .button.update').show();
                $('.update-div').show();
                localStorage['api_stb'] = 'true';
                return true;
            }
            else if (json_version_data.value != extention_get_web_api_ver_val) {
                console.log("json ", json_version_data.value);
                console.log("extension ", extention_get_web_api_ver_val);
                $('.update-div').children().hide().parent().find('.error-2').show();
                $('.button.cancel, .button.update').show();
                $('.update-div').show();
                localStorage['api_stb'] = 'true';
                return true;
            }
            else if (json_version_data.value != j.version.web_api || (j.version.base_struct != "02.01.02.01.01.06")) {
                console.log('update start');
                $('.update-div').find('.error-1, .error-2').hide();
                if (j.version.base_struct != "02.01.02.01.01.06") {
                    $('.text-tree').show();
                    $('.text-one').hide();
                }
                else {
                    $('.update-div').find('.text-one .version').text(j.version.web_api + '.x');
                    $('.text-tree').hide();
                    $('.text-one').show();
                }
                $('.update-div').find('.text-two .version').text(manifestData.version);
                $('.text-two, .update-div').show();
                $('.button.update').on('touch click', function (event) {
                    var oReq = new XMLHttpRequest();
                    oReq.open("GET", 'images/' + model + '_flash_full.bin', true);
                    oReq.responseType = "blob";
                    oReq.onload = function (oEvent) {
                        var arrayBuffer = oReq.response; // Note: not oReq.responseText
                        if (arrayBuffer) {
                            $('.text-one, .text-two,.text-tree, .button.cancel, .button.update').hide();
                            $('.navbar-toggle').addClass('disabled').attr('disabled', true);
                            $('.search_icon').hide();
                            sendBlobUpdate(arrayBuffer);
                        }
                    };
                    oReq.send(null);
                    $('.button.cancel').on('touch click', function (event) {
                        $('.button.cancel, .button.update, .update-div').hide();
                    });
                    $('.button.cancel, .button.update, .update-div').show();
                    localStorage['api_stb'] = 'true';
                    return true;
                });
            }
            else if (j.version.web_api == json_version_data.value) {
                console.log(j.version.web_api, json_version_data.value);
                std_ver = j.version.stb.split(' ')[1];
                if (std_ver != json_version_data_stb.value) {
                    if (std_ver < json_version_data_stb.value) {
                        $('.stb-update.up').show();
                    }
                }
                localStorage['api_stb'] = 'true';
                return true;
            }
            return false;
        }
        window.checkVersion = checkVersion;
        //-----------------------------------------------------------------------
        function set_voltage_and_current(lnb_current, lnb_voltage, pol_, dmd) {
            if (dmd == 0) {
                if (lnb_current != undefined) {
                    $('#LNB_ma').text(lnb_current);
                    if (pol_ == 0) {
                        if (lnb_current <= global_settings_limits.limits.lnb.i.h.bad_1 || lnb_current >= global_settings_limits.limits.lnb.i.h.bad_2) $('#LNB_ma').parent().addClass('red').removeClass('yellow');
                        else if ((lnb_current > global_settings_limits.limits.lnb.i.h.good_1 && lnb_current < global_settings_limits.limits.lnb.i.h.good_2) || (lnb_current > global_settings_limits.limits.lnb.i.h.good_3 && lnb_current < global_settings_limits.limits.lnb.i.h.good_4)) $('#LNB_ma').parent().removeClass('red');
                        else if (lnb_current >= global_settings_limits.limits.lnb.i.h.fine_1 && lnb_current <= global_settings_limits.limits.lnb.i.h.fine_2) $('#LNB_ma').parent().removeClass('red yellow');
                    }
                    else {
                        if (lnb_current <= global_settings_limits.limits.lnb.i.v.bad_1 || lnb_current >= global_settings_limits.limits.lnb.i.v.bad_2) $('#LNB_ma').parent().addClass('red').removeClass('yellow');
                        else if ((lnb_current > global_settings_limits.limits.lnb.i.v.good_1 && lnb_current < global_settings_limits.limits.lnb.i.v.good_2) || (lnb_current > global_settings_limits.limits.lnb.i.v.good_3 && lnb_current < global_settings_limits.limits.lnb.i.v.good_4)) $('#LNB_ma').parent().removeClass('red');
                        else if (lnb_current >= global_settings_limits.limits.lnb.i.v.fine_1 && lnb_current <= global_settings_limits.limits.lnb.i.v.fine_2) $('#LNB_ma').parent().removeClass('red yellow');
                    }
                }
                if (lnb_voltage != undefined) {
                    volt_ = +(lnb_voltage / 1000).toFixed(1);
                    $('#LNB_v').text(volt_);
                    if (pol_ == 0) {
                        if (volt_ <= global_settings_limits.limits.lnb.v.h.bad_1 || volt_ >= global_settings_limits.limits.lnb.v.h.bad_2) $('#LNB_v').parent().addClass('red').removeClass('yellow');
                        else if ((volt_ > global_settings_limits.limits.lnb.v.h.good_1 && volt_ < global_settings_limits.limits.lnb.v.h.good_2) || (volt_ > global_settings_limits.limits.lnb.v.h.good_3 && volt_ < global_settings_limits.limits.lnb.v.h.good_4)) $('#LNB_v').parent().removeClass('red');
                        else if (volt_ >= global_settings_limits.limits.lnb.v.h.fine_1 && volt_ <= global_settings_limits.limits.lnb.v.h.fine_2) $('#LNB_v').parent().removeClass('red yellow');
                    }
                    else {
                        if (volt_ <= global_settings_limits.limits.lnb.v.v.bad_1 || volt_ >= global_settings_limits.limits.lnb.v.v.bad_2) $('#LNB_v').parent().addClass('red').removeClass('yellow');
                        else if ((volt_ > global_settings_limits.limits.lnb.v.v.good_1 && volt_ < global_settings_limits.limits.lnb.v.v.good_2) || (volt_ > global_settings_limits.limits.lnb.v.v.good_3 && volt_ < global_settings_limits.limits.lnb.v.v.good_4)) $('#LNB_v').parent().removeClass('red');
                        else if (volt_ >= global_settings_limits.limits.lnb.v.v.fine_1 && volt_ <= global_settings_limits.limits.lnb.v.v.fine_2) $('#LNB_v').parent().removeClass('red yellow');
                    }
                }
            }
            else {}
        }
        window.set_voltage_and_current = set_voltage_and_current;

        function set_rssi(lpg, dmd) {
            if (lpg != undefined) {
                if (dmd == 0) {
                    tv_ = (112 - +lpg / 100).toFixed(0);
                }
                else {
                    tv_ = (+lpg + 107.5).toFixed(0);
                }
                if (tv_ < global_settings_limits.limits.signal.rssi.red_min || tv_ >= global_settings_limits.limits.signal.rssi.red_max) $("#RSII_dBuV").parent().addClass('red').removeClass('yellow');
                else if ((tv_ >= global_settings_limits.limits.signal.rssi.yellow_min_1 && tv_ < global_settings_limits.limits.signal.rssi.yellow_min_2) || (tv_ >= global_settings_limits.limits.signal.rssi.yellow_max_1 && tv_ < global_settings_limits.limits.signal.rssi.yellow_max_2)) $("#RSII_dBuV").parent().addClass('yellow').removeClass('red');
                else if (tv_ >= global_settings_limits.limits.signal.rssi.green_min && tv_ < global_settings_limits.limits.signal.rssi.green_max) $("#RSII_dBuV").parent().removeClass('red yellow');
                $("#RSII_dBuV").text(tv_);
            }
            else $('#spectrum_only_7').addClass('red');
        }
        window.set_rssi = set_rssi;

        function set_lm_db(lm_snr) {
            /* moving_lm_cn.push(lm_snr);
             console.log('moving_lm_cn=', moving_lm_cn);
             if (moving_lm_cn.length > moving_size) moving_lm_cn.shift();
             lm_snr = 0;
             for (let s in moving_lm_cn) {
                 lm_snr += moving_lm_cn[s];
                 //console.log("sum=", lm_snr, "+item_i=", s, '+moving_lm[s]=', moving_lm[s]);
             };
             lm_snr = +(lm_snr / moving_lm_cn.length).toFixed(1);
             console.log('lm_snr=', lm_snr);*/
            //------------------------------------------
            $("#lm_db").html(lm_snr.toFixed(1));
            if (lm_snr < global_settings_limits.limits.signal.lm.red) $("#lm_db").parent().addClass('red').removeClass('yellow');
            else if (lm_snr >= global_settings_limits.limits.signal.lm.yellow_1 && lm_snr < global_settings_limits.limits.signal.lm.yellow_2) $("#lm_db").parent().addClass('yellow').removeClass('red');
            else if (lm_snr >= global_settings_limits.limits.signal.lm.green) $("#lm_db").parent().removeClass('red yellow');
        }
        window.set_lm_db = set_lm_db;

        function set_cn(cn_value) {
            /*console.log('moving_cn=', moving_cn);
            moving_cn.push(cn_value);
            if (moving_cn.length > moving_size) moving_cn.shift();
            cn_value = 0;
            for (let s in moving_cn) {
                cn_value += moving_cn[s];
                //console.log("sum=", cn_value, "+item_i=", s, '+moving_snr[s]=', moving_snr[s]);
            };
            cn_value = +(cn_value / moving_cn.length).toFixed(1);
            console.log('cn_value=', cn_value);*/
            //------------------------------------------------
            selector = '#spectrum_only #cnr_value .list-div';
            if (cn_value > global_settings_limits.limits.signal.cn.red) $(selector).eq(0).removeClass('red');
            else $(selector).eq(0).addClass('red');
            cn_value = +cn_value;
            $(selector + ' .value').eq(0).text(cn_value.toFixed(1));
            $('#snr_only_snr .value').text(cn_value.toFixed(1));
        }
        window.set_cn = set_cn;

        function signal_line_width(cn_value) {
            /*console.log('moving_snr=', moving_snr);
            moving_snr.push(cn_value);
            if (moving_snr.length > moving_size) moving_snr.shift();
            cn_value = 0;
            for (let s in moving_snr) {
                cn_value += moving_snr[s];
                //console.log("sum=", cn_value, "+item_i=", s, '+moving_snr[s]=', moving_snr[s]);
            };
            cn_value = +(cn_value / moving_snr.length).toFixed(1);
            console.log('cn_value=', cn_value);*/
            //-----------------------------------------
            if (cn_value < 0) cn_value = 0;
            if (cn_value > 20) cn_value = 20;
            pr_ = ((cn_value / 20).toFixed(1)) * 100;
            $('#snr_only_scala .signal-line').width(pr_ + '%');
        }
        window.signal_line_width = signal_line_width;

        function snr_minus_lm(snr, lm_snr, dmd) {
            /*console.log('moving_cnr=', moving_cnr);
            moving_cnr.push(snr);
            if (moving_cnr.length > moving_size) moving_cnr.shift();
            snr = 0;
            for (let s in moving_cnr) {
                snr += moving_cnr[s];
                //console.log("sum=", cn_value, "+item_i=", s, '+moving_snr[s]=', moving_snr[s]);
            };
            snr = +(snr / moving_cnr.length).toFixed(1);
            console.log('snr=', snr);
            //------------------------------------
            console.log('moving_lmsnr=', moving_lmsnr);
            moving_lmsnr.push(lm_snr);
            if (moving_lmsnr.length > moving_size) moving_lmsnr.shift();
            lm_snr = 0;
            for (let s in moving_lmsnr) {
                lm_snr += moving_lmsnr[s];
                //console.log("sum=", cn_value, "+item_i=", s, '+moving_snr[s]=', moving_snr[s]);
            };
            lm_snr = +(lm_snr / moving_lmsnr.length).toFixed(1);
            console.log('lm_snr=', lm_snr);*/
            //-------------------------------------
            v4 = 20;
            if (dmd != 0) v4 = 40;
            v1 = snr;
            v2 = lm_snr;
            if (v1 < 0) v1 = 0;
            if (v1 > v4) {
                v2 = v2 - (v1 - v4);
                v1 = v4;
            };
            v3 = ((v1 - v2) / v4);
            v1_ = ((v1 / v4) * 100) + '%';
            $('#snr_only_scala .snr').width(v1_);
            $('#snr_only_scala .snr_minus_lm').width(((v3 * 100) % 100) + '%');
            if (lm_snr > 0) $('#spectrum_only #cnr_value .list-div').removeClass('red');
            else $('#spectrum_only #cnr_value .list-div').addClass('red');
        }
        window.snr_minus_lm = snr_minus_lm;

        function set_carrier_offset(carrier_offset, dmd) {
            if (dmd != 0) return;
            if (carrier_offset == 99999999 || carrier_offset == -99999999) {
                $('#carrier_offset').text('-.-').parent().addClass('red').removeClass('yellow');
            }
            else {
                $('#carrier_offset').text(carrier_offset);
                if (carrier_offset > global_settings_limits.limits.signal.carrier_offset.red_1 || carrier_offset < global_settings_limits.limits.signal.carrier_offset.red_2) $('#carrier_offset').parent().addClass('red').removeClass('yellow');
                else if (carrier_offset > global_settings_limits.limits.signal.carrier_offset.yellow_1 || carrier_offset < global_settings_limits.limits.signal.carrier_offset.yellow_2) $("#carrier_offset").parent().addClass('yellow').removeClass('red');
                else if (carrier_offset < global_settings_limits.limits.signal.carrier_offset.green_1 || carrier_offset > global_settings_limits.limits.signal.carrier_offset.green_2) $("#carrier_offset").parent().removeClass('red yellow');
            }
        }
        window.set_carrier_offset = set_carrier_offset;

        function set_3d_protocol(version) {
            if (version != undefined) {
                if (version == '0000') {
                    $('#3D_protocol').text('-.-');
                    $('#spectrum_only_5').addClass('red');
                }
                else {
                    $('#spectrum_only_5').removeClass('red');
                    $("#3D_protocol").text((version / 100).toFixed(2));
                }
            }
            else {
                $('#spectrum_only_5').addClass('red');
                $('#3D_protocol').text('-.-');
            }
        }
        window.set_3d_protocol = set_3d_protocol;
        var polar_name = ['H', 'V', 'L', 'R'],
            fec_name = [
      'undefined'
      , "1/2"
      , "2/3"
      , "3/4"
      , "5/6"
      , "7/8"
      , "8/9"
      , "3/5"
      , "4/5"
      , "9/10"
      , ''
      , ''
      , ''
      , ''
      , ''
      , resolveMLStringId('js_translate_1')
    , ],
            mod_name = ["Auto", "QPSK", "8PSK", "16-QAM"],
            sys_name = ["DVBS", "DVBS2"];

        function get_polar_name(id) {
            return polar_name[id];
        }
        window.get_polar_name = get_polar_name;

        function get_fec_name(id) {
            return fec_name[id];
        }
        window.get_fec_name = get_fec_name;

        function get_mod_name(id) {
            return mod_name[id];
        }
        window.get_mod_name = get_mod_name;

        function get_sys_name(id) {
            return sys_name[id];
        }
        window.get_sys_name = get_sys_name;

        function show_channels(measure) {
            $('.channel_provider, .channel-line').remove();
            o_ = {};
            providers = [];
            for (var i = 0; i < measure.service_data.channel_num; i++) {
                if (o_[measure.service_data.channel_list[i].provider] == undefined) o_[measure.service_data.channel_list[i].provider] = [];
                c_ = '<div class="channel-line list clearfix"><div class="channel-name">' + measure.service_data.channel_list[i].name + '</div><div class="channel-is-scrambled">' + (measure.service_data.channel_list[i].scrambled ? "$" : "") + '</div></div>';
                o_[measure.service_data.channel_list[i].provider].push(c_);
            }
            if ($('.channels-wrapper').length > 0) {
                c__1 = $('.channels-wrapper');
            }
            else {
                c__1 = document.createElement('div');
                $(c__1).addClass('channels-wrapper');
            }
            for (key in o_) {
                c_ = '<div class="channel_provider">[' + key + ']</div>';
                $(c__1).append(c_);
                o_[key].forEach(function (el, id) {
                    $(c__1).append(el);
                });
            }
            $('#nit_orbit_position_3').after(c__1);
            $(c__1).height($(c__1).height());
        }
        window.show_channels = show_channels;

        function get_set_3d_val(set_id) {
            if (localStorage['3d_' + hw_id + '_' + set_id]) d3_select_val = localStorage['3d_' + hw_id + '_' + set_id];
            else d3_select_val = undefined;
            if (d3_select_val == 'on') d3_select_val = 'auto';
            return d3_select_val;
        }
        window.get_set_3d_val = get_set_3d_val;

        function return_lnb_alfa() {
            // console.log(
            //   'return_lnb_alfa',
            //   parseFloat(localStorage['reducer_alfa']).toFixed(2),
            //   localStorage['reducer_alfa'] ? parseFloat(localStorage['reducer_alfa']).toFixed(2) : 0
            // );
            return localStorage['reducer_alfa'] ? parseFloat(localStorage['reducer_alfa']).toFixed(1) : 0;
        }
        window.return_lnb_alfa = return_lnb_alfa;

        function return_lnb_beta() {
            return localStorage['reducer_beta'] ? parseFloat(localStorage['reducer_beta']).toFixed(1) : 0;
        }
        window.return_lnb_beta = return_lnb_beta;

        function return_lnb_gamma() {
            return localStorage['reducer_gamma'] ? parseFloat(localStorage['reducer_gamma']).toFixed(1) : 0;
        }
        window.return_lnb_gamma = return_lnb_gamma;

        function return_lnb_alfa_ripples() {
            return (+localStorage['ripples_alfa']).toFixed(1);
        }
        window.return_lnb_alfa_ripples = return_lnb_alfa_ripples;

        function return_lnb_beta_ripples() {
            return (+localStorage['ripples_beta']).toFixed(1);
        }
        window.return_lnb_beta_ripples = return_lnb_beta_ripples;

        function return_lnb_gamma_ripples() {
            return (+localStorage['ripples_gamma']).toFixed(1);
        }
        window.return_lnb_gamma_ripples = return_lnb_gamma_ripples;
        //====================================================================================
        function return_antenn_manufacturer() {
            //console.log(localStorage['antenns']);
            if ([localStorage['antenns']] != "-1") return antenns.dish_list[localStorage['antenns']].manufacturer;
            return "";
        }
        window.return_antenn_manufacturer = return_antenn_manufacturer;

        function return_antenn_model() {
            //console.log(localStorage['antenna_name']);
            if (localStorage['antenna_name'] != "-1") return antenns.dish_list[localStorage['antenns']].model[localStorage['antenna_name']].name;
            return "";
        }
        window.return_antenn_model = return_antenn_model;

        function return_antenn_diametr() {
            if (localStorage['antenna_name'] != "-1") return antenns.dish_list[localStorage['antenns']].model[localStorage['antenna_name']].diametr;
            return "";
        }
        window.return_antenn_diametr = return_antenn_diametr;

        function return_antenn_offset() {
            if (localStorage['antenna_name'] != "-1") return antenns.dish_list[localStorage['antenns']].model[localStorage['antenna_name']].offset;
            return "";
        }
        window.return_antenn_offset = return_antenn_offset;

        function return_antenn_offset_type() {
            if (localStorage['antenna_name'] != "-1") return antenns.dish_list[localStorage['antenns']].model[localStorage['antenna_name']].offset_type;
            return "";
        }
        window.return_antenn_offset_type = return_antenn_offset_type;
        //================================================================
        var antenns_return = [];
        var antenn_load = false;
        var antenns = antenna_list;
        //   console.log(localStorage['added_dish']);
        //   console.log(antenns, antenns.dish_list);
        if (localStorage['added_dish'] != undefined && localStorage['added_dish'] != '') {
            added_dish = JSON.parse(localStorage['added_dish']);
            added_dish.dish_list.forEach(function (el, id) {
                if (antenns.dish_list[id] == undefined) antenns.dish_list.push({
                    manufacturer: el.manufacturer,
                    model: []
                });
                if (el.model.length > 0) {
                    el.model.forEach(function (el1, id1) {
                        el1.offset = parseFloat(el1.offset);
                        antenns.dish_list[id].model.push(el1);
                    });
                }
            });
        }
        while (true) {
            callback = antenns_return.shift();
            if (callback == undefined) break;
            callback(antenns);
        }
        antenn_load = true;
        //================================================================
        function get_antenns(callback) {
            if (antenn_load) callback(antenns);
            else antenns_return.push(callback);
        }
        window.get_antenns = get_antenns;
        //================================================================
        var a = [],
            b = [],
            g = [];

        function reducer(accumulator, currentValue) {
            return accumulator + currentValue;
        }

        function set_last_alfa_beta_gamma(alfa, beta, gamma) {
            // console.log('push', alfa, beta, gamma);
            a.push(alfa);
            if (+gamma < 0) beta = -180 - +beta
            b.push(beta);
            g.push(gamma);
            if (a.length > 20) a.shift();
            if (b.length > 20) b.shift();
            if (g.length > 20) g.shift();
            if (a.length == 20) {
                localStorage['reducer_alfa'] = a.reduce(reducer) / 20;
                //         console.log(a.toString(), localStorage['reducer_alfa']);
                localStorage['ripples_alfa'] = Math.abs(Math.max.apply(Math, a) - Math.min.apply(Math, a));
                // console.log('ripples',localStorage['ripples_alfa'],Math.max.apply(Math, a) - Math.min.apply(Math, a));
            }
            if (b.length == 20) {
                localStorage['reducer_beta'] = b.reduce(reducer) / 20;
                localStorage['ripples_beta'] = Math.abs(Math.max.apply(Math, b) - Math.min.apply(Math, b));
                // console.log(
                //   b.toString(),
                //   localStorage['reducer_beta'],
                //   Math.max.apply(Math, b) - Math.min.apply(Math, b)
                // );
            }
            if (g.length == 20) {
                localStorage['reducer_gamma'] = g.reduce(reducer) / 20;
                localStorage['ripples_gamma'] = Math.abs(Math.max.apply(Math, g) - Math.min.apply(Math, g));
                // console.log(
                //   g.toString(),
                //   localStorage['reducer_gamma'],
                //   Math.max.apply(Math, g) - Math.min.apply(Math, g)
                // );
            }
        }
        window.set_last_alfa_beta_gamma = set_last_alfa_beta_gamma;

        function clear_reducers() {
            localStorage['reducer_alfa'] = 360;
            localStorage['reducer_beta'] = 360;
            localStorage['reducer_gamma'] = 360;
            localStorage['ripples_alfa'] = 0;
            localStorage['ripples_beta'] = 0;
            localStorage['ripples_gamma'] = 0;
            a.splice(0, a.length);
            b.splice(0, b.length);
            g.splice(0, g.length);
        }
        window.clear_reducers = clear_reducers;
    });
})(jQuery);
/* Elevation angle */
function elevation(satlong, eslat, eslong) {
    longdiffr = (eslong - satlong) / 57.29578;
    eslatr = eslat / 57.29578;
    r1 = 1 + 35786 / 6378.16;
    v1 = r1 * Math.cos(eslatr) * Math.cos(longdiffr) - 1;
    v2 = r1 * Math.sqrt(1 - Math.cos(eslatr) * Math.cos(eslatr) * Math.cos(longdiffr) * Math.cos(longdiffr));
    eselevation = 57.29578 * Math.atan(v1 / v2);
    //return eselevation;
    if (eselevation < 30) eselrefracted = (eselevation + Math.sqrt(eselevation * eselevation + 4.132)) / 2
    else eselrefracted = eselevation;
    if (eselrefracted < 1) {
        // added 18 Oct 1998
        // refraction correction makes satellites below horizon
        // appear to be marginally visible so to avoid this anomaly
        // results under 1 deg are displayed as " < 1 ".  Attempts at
        // very low elevation under 5deg will be subject to severe scintillation
        eselrefracted = "< 1";
        return eselrefracted;
    }
    else {
        return eselrefracted.toFixed(2);
    }
}
/* LNB skew */
function tilt(satlong, eslat, eslong) {
    // console.log(satlong, eslat, eslong);
    longdiffr = (satlong - eslong) / 57.29578;
    eslatr = eslat / 57.29578;
    poltilt = -57.29578 * Math.atan(Math.sin(longdiffr) / Math.tan(eslatr));
    return poltilt;
}
/* Azimuth */
function azimut(latitude, longtitude, sat_grad) {
    var k, a, b, c;
    /* tan(90) = +- */
    if (latitude == 90.0) latitude = 89.99;
    /* tan(0) = 0 */
    if (latitude == 0.0) latitude = 0.01;
    /* переводим углы в радианы */
    k = Math.PI / 180.0;
    a = latitude * k;
    b = longtitude * k;
    c = sat_grad * k;
    //var cos = 180 - Math.atan(Math.tan(c-b)/Math.sin(a))/k;
    return 180 - Math.atan(Math.tan(c - b) / Math.sin(a)) / k;
}

function azimuth(satlong, eslat, eslong) {
    longdiffr = (eslong - satlong) / 57.29578;
    esazimuth = 180 + 57.29578 * Math.atan(Math.tan(longdiffr) / Math.sin((eslat / 57.29578)));
    if (eslat < 0) esazimuth = esazimuth - 180;
    if (esazimuth < 0) esazimuth = esazimuth + 360.0;
    return esazimuth;
}
if (localStorage['alfa_correction'] == undefined) localStorage['alfa_correction'] = 0;
if (localStorage['beta_correction'] == undefined) localStorage['beta_correction'] = 0;
if (localStorage['gamma_correction'] == undefined) localStorage['gamma_correction'] = 0;

function sckew_delta_function_calculate(version_3d, alfa, beta, gamma, correction) {
    var offset = 0;
    if (!correction) bc = parseFloat(localStorage['beta_correction']);
    else bc = correction;
    // console.log('sckew-original', version_3d, bc);
    if (version_3d == "0101") {
        offset = -45 + bc;
    }
    if (version_3d == "0102") {
        //       offset = alfa + beta + gamma + bc;
        offset = 0; // for testing
    }
    return offset;
}

function elevation_delta_function_calculate(version_3d, alfa, beta, gamma, correction) {
    var offset = 0;
    if (!correction) ac = parseFloat(localStorage['alfa_correction']);
    else ac = correction;
    // console.log('elevation_orig', version_3d, ac);
    if (version_3d == "0101") {
        offset = 0 + ac;
    }
    if (version_3d == "0102") {
        //          offset = alfa + beta + gamma + ac;
        offset = 0; // for testing
    }
    return offset;
}
//=========================================================================
var eventListnerFunction = [];
var eventListnerFunction_i = 0;

function setEventListner(callback_function) {
    eventListnerFunction_i++;
    console.log('eventListnerFunction_i=', eventListnerFunction_i);
    setTimeout(function () {
        eventListnerFunction.push(callback_function);
    }, 500);
    return eventListnerFunction_i - 1;
}
//=================================================================================
var discovering_mode = false;
if ((localStorage['resiser_ip'] == undefined) || (localStorage['boxserial'] == undefined)) {
    discovering_mode = true;
}

function setFPS(counter) {
    $('#fps').text(counter);
    if (counter > global_settings_limits.limits.fps.yellow_1 && counter < global_settings_limits.limits.fps.yellow_2) {
        $('#fps').parent().addClass('yellow').removeClass('red');
    }
    else if (counter <= global_settings_limits.limits.fps.red) {
        $('#fps').parent().addClass('red').removeClass('yellow');
    }
    else {
        $('#fps').parent().removeClass('red yellow');
    }
}
window.setFPS = setFPS;

function deleteEventListner(list_id) {
    if (list_id > -1) {
        if (eventListnerFunction[list_id]) {
            eventListnerFunction.splice(list_id, 1);
            eventListnerFunction_i--;
        }
    }
}
var burger_menu_open_is_work = true;
var burger_menu_close_is_work = true;

function burger_menu_open_work(work) {
    burger_menu_open_is_work = work;
}

function burger_menu_close_work(work) {
    burger_menu_close_is_work = work;
}
jQuery(document).on('burger-menu-open', function (event) {
    if (burger_menu_open_is_work) sendComandToResiver('commonEvent', 'get', {});
});
jQuery(document).on('burger-menu-close', function (event) {
    if (burger_menu_close_is_work) send_last_event_command();
});
//---------------------------------------------------
document.addEventListener('deviceready', onDeviceReady1, false);
