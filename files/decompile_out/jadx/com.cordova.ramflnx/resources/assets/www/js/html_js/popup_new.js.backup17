var networkState = navigator.connection.type;
var states = {};
let dbg = document.getElementById("debug1");
let userScrolledUp = false;
let lastScrollTop = 0;
let currentInterfaceName = 'Unknown Interface';
let allInterfaces = [];
let isScanningActive = false;

// Function to determine interface names based on connection type and available interfaces
function getInterfaceNames(connectionType) {
    let interfaces = [];
    
    // Try to detect multiple active interfaces based on connection type
    switch(connectionType) {
        case Connection.WIFI:
            // For WiFi, show common WiFi interfaces that might be active
            interfaces = ['wlan0', 'wlan1'];
            break;
        case Connection.CELL_2G:
        case Connection.CELL_3G:
        case Connection.CELL_4G:
            // For cellular, show common cellular interfaces
            interfaces = ['rmnet_data0', 'rmnet_data1', 'rmnet0'];
            break;
        case Connection.ETHERNET:
            // For ethernet, show common ethernet interfaces
            interfaces = ['eth0', 'eth1'];
            break;
        case Connection.UNKNOWN:
        default:
            // For unknown, try to show common interfaces that might be active
            interfaces = ['wlan0', 'rmnet_data0', 'eth0'];
    }
    
    // Store all interfaces for later use
    allInterfaces = interfaces;
    return interfaces.join(',');
}

// Function to get active interfaces based on current network state
function getActiveInterfaces() {
    let activeInterfaces = [];
    
    // Check if we have multiple connection types active
    // This is a simplified approach - in reality, we'd need to check actual interface status
    
    // Always include the primary interface for current connection
    const primaryInterface = getInterfaceName(networkState);
    activeInterfaces.push(primaryInterface);
    
    // Add common secondary interfaces that might be active
    switch(networkState) {
        case Connection.WIFI:
            // WiFi might also have cellular backup
            activeInterfaces.push('rmnet_data0');
            break;
        case Connection.CELL_2G:
        case Connection.CELL_3G:
        case Connection.CELL_4G:
            // Cellular might also have WiFi hotspot
            activeInterfaces.push('wlan0');
            break;
        case Connection.ETHERNET:
            // Ethernet might also have WiFi
            activeInterfaces.push('wlan0');
            break;
    }
    
    // Remove duplicates and return
    return [...new Set(activeInterfaces)].join(',');
}

// Function to get interface name for single display (backward compatibility)
function getInterfaceName(connectionType) {
    const interfaces = getInterfaceNames(connectionType);
    return interfaces.split(',')[0]; // Return first interface for single display
}

// Track user scroll behavior in debug console
function trackDebugScroll() {
    if (dbg) {
        dbg.addEventListener('scroll', function() {
            const currentScrollTop = dbg.scrollTop;
            const scrollHeight = dbg.scrollHeight;
            const clientHeight = dbg.clientHeight;
            
            // Check if user scrolled up from bottom
            if (currentScrollTop < lastScrollTop) {
                userScrolledUp = true;
            }
            // Check if user is at bottom
            else if (currentScrollTop + clientHeight >= scrollHeight - 5) {
                userScrolledUp = false;
            }
            
            lastScrollTop = currentScrollTop;
        });
    }
}

// Helper function to update debug content while respecting scroll state
function updateDebugContent(content, color) {
    if (dbg) {
        const wasAtBottom = !userScrolledUp;
        dbg.innerHTML = content;
        if (color) {
            dbg.style.color = color;
        }
        
        // Only auto-scroll to bottom if user was already at bottom
        if (wasAtBottom) {
            setTimeout(() => {
                dbg.scrollTop = dbg.scrollHeight;
            }, 10);
        }
    }
}
let search_on = false;
let ipnumbers = [],
    ip_pack = [];
//-----------------------------------------------------------------------------------
function onDeviceReady() {
    var info = device;
    
    // Initialize scroll tracking for debug console
    trackDebugScroll();
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
    //---------------------------------------------------------------------------------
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
    //---------------------------------------------------------------------
    (function ($) {
        $(function () {
            //===================================================================
            if (localStorage['boxserial'] == undefined) search_on = true;
            if (localStorage['last_playlist'] == undefined) localStorage['last_playlist'] = 0;
            if (localStorage['last_category'] == undefined) localStorage['last_category'] = 0;
            if (localStorage['icons'] == undefined) localStorage['icons'] = 'medium';
            if (localStorage['theme'] == undefined) localStorage['theme'] = 'day';
            if (localStorage['app'] == undefined) localStorage['app'] = 'beginner';
            if (localStorage['style'] == undefined) localStorage['style'] = 'slider';
            if (localStorage['mlrLangInUse'] == undefined) localStorage['mlrLangInUse'] = 'English';
            if (localStorage['playlist'] == undefined) localStorage['playlist'] = 0
            $('#style-menu').val(localStorage['style']);
            $('.burger-toggle ul.menu').css('max-height', ($(document).height() - $('#burger_header').height() - 0) + 'px');

            function url_to_command(comand) {
                resiver_url = "http://" + localStorage['resiser_ip'] + "/public?command=";
                return resiver_url + '' + comand;
            }
            //------network type/dhcp mask checker-------------------------------------
            //---mask checker-----------------------------------------------------------
            var maskchecker = setInterval(function () {
                DHCPInfo.getDHCPInfo(sucs, errs);
                //  console.log("dhcp check 0.5 sec loop started")
            }, 1000);
            //-------------------------------------------------------
            function errs(e) {
                updateDebugContent(states[networkState] + "</br>" + JSON.stringify(e) + "</br>", "#e30613");
                //   console.log("DHCP ERROR. System stopped. ", JSON.stringify(e));
            };

            function fixArabicNumbers(str) {
                if (str != undefined) {
                    var persianNumbers = [/۰/g, /۱/g, /۲/g, /۳/g, /۴/g, /۵/g, /۶/g, /۷/g, /۸/g, /۹/g];
                    var arabicNumbers = [/٠/g, /١/g, /٢/g, /٣/g, /٤/g, /٥/g, /٦/g, /٧/g, /٨/g, /٩/g];
                    for (var i = 0; i < 10; i++) {
                        str = str.replace(persianNumbers[i], i);
                        str = str.replace(arabicNumbers[i], i);
                    }
                }
                return str;
            }

            function sucs(results) {
                //console.log(JSON.stringify(results));
                //------------net checking-----------------------------------------------
                networkState = navigator.connection.type;
                states = {};
                states[Connection.UNKNOWN] = 'UNKNOWN Connection';
                states[Connection.ETHERNET] = 'ETHERNET Connection';
                states[Connection.WIFI] = 'WI-FI Connection';
                states[Connection.CELL_2G] = 'CELL 2G Connection';
                states[Connection.CELL_3G] = 'CELL 3G Connection';
                states[Connection.CELL_4G] = 'CELL 4G Connection';
                states[Connection.NONE] = 'OFFLINE';
                // Don't update debug content here - let other functions handle the 7-line layout
                // updateDebugContent(states[networkState]);
                //-----------------------------------------------------------------------
                a2 = results;
                b2 = "";
                d2 = [];
                e2 = [];
                net_err = false;
                //   console.log("ipnumbers.length = ", ipnumbers.length);
                //console.log(a2.gateway, a2.ipaddr, a2.Ipv6.length, a2.Ipv6);
			    a2.dns1 = fixArabicNumbers(a2.dns1);
                a2.dns2 = fixArabicNumbers(a2.dns2);
                a2.gateway = fixArabicNumbers(a2.gateway);
                a2.ipaddr = fixArabicNumbers(a2.ipaddr);
                a2.netmask = fixArabicNumbers(a2.netmask);
                if (a2.Ipv6.length != 0) {
                    // Check if we have a valid IP address (either from gateway or direct IP)
                    if (a2.ipaddr != "0.0.0.0") {
                        d2.push(a2.ipaddr);
                        request_ip_ = fixArabicNumbers(a2.ipaddr);
                        // Check if this looks like a hotspot IP (common hotspot ranges)
                        if (a2.ipaddr.startsWith("192.168.43.") || a2.ipaddr.startsWith("192.168.4.") || 
                            a2.ipaddr.startsWith("192.168.137.") || a2.ipaddr.startsWith("10.0.0.")) {
                            b2 += " Hotspot mode";
                        } else {
                            b2 += " Router mode";
                        }
                    }
                    else if (a2.gateway != "0.0.0.0") {
                        // Fallback: use gateway if IP is 0.0.0.0 but gateway is valid
                        d2.push(a2.gateway);
                        request_ip_ = fixArabicNumbers(a2.gateway);
                        b2 += " Gateway mode";
                    }
                    else {
                        // Fallback to IPv6 addresses
                        for (var value of a2.Ipv6) {
                            c2 = Object.values(value);
                            //console.log(value, c1, c1[0].slice(0, 8));
                            if (c2[0].slice(0, 8) == "192.168." || c2[0].slice(0, 3) == "10.") {
                                e2.push(c2[0]);
                                request_ip_ = fixArabicNumbers(c2[0]);
                            };
                        };
                        if (e2.length != 0) {
                            b2 += " AP mode";
                        }
                    }
                    
                    if ((e2.length == 0) && (d2.length == 0)) {
                        b2 = "</br>Switch ON HotSpot</br>and</br>Connect WI-FI";
                        net_err = true;
                    }
                }
                else {
                    b2 = "</br>Launch HotSpot</br>and</br>Connect WI-FI";
                    net_err = true;
                }
                //console.log(d1);
                //console.log(e1);
                //console.log("b2", b2);
                if (net_err == false) {
                    // Color will be handled by updateDebugContent
                    //  console.log("network is ready to work");
                    if (localStorage['resiser_ip'] != undefined) {
                        if (localStorage['resiser_ip'].slice(0, (1 + localStorage['resiser_ip'].lastIndexOf("."))) == request_ip_.slice(0, (1 + request_ip_.lastIndexOf(".")))) {
                            //   console.log(localStorage['resiser_ip'], request_ip_);
                            //   console.log("old ip and new ip mask are SAME --> will connect");
                            search_on = false;
                            if (discovering_mode == true) search_on = true;
                            //DHCPInfo.getDHCPInfo(success, err)
                            //discovering_mode = true; //false;
                        }
                        else {
                            //   console.log(localStorage['resiser_ip'], request_ip_);
                            localStorage.removeItem('resiser_ip');
                            //   console.log(localStorage['resiser_ip'], request_ip_);
                            //console.log("old ip and new ip mask is not same --> will restart page and discovering")
                            search_on = true;
                            localStorage.removeItem('resiser_ip');
                            //      $('body').removeClass('ip-checked-success');
                            //      for (i = 0; i < ipnumbers.length; i++) {
                            //         $('#results tr:last-child').remove();
                            //     }
                            //    $('#results').hide;
                            //ipnumbers = [];
                            location.reload();
                            return
                        }
                    }
                    else {
                        //  console.log(localStorage['resiser_ip'], request_ip_);
                        //  console.log("old ip is undefined --> will discovering")
                        search_on = true;
                    }
                    //      }
                    //      else {
                    //          location.reload();
                    //          return
                }
                else {
                    // Color will be handled by updateDebugContent
                    //console.log("network error. stop operations. waiting ready. will restart page");
                    localStorage.removeItem('resiser_ip');
                    location.reload();
                    return
                };
                // Always show all 7 lines to prevent content shifting
                let content = states[networkState] + b2 + "</br>";
                content += "<br/>"; // Line 2: Empty status
                content += "Interface: " + currentInterfaceName + "<br/>"; // Line 3: Interface name
                
                // Add STB ID line (always present)
                if (localStorage['boxserial'] != undefined) {
                    content += "STB ID: " + localStorage['boxserial'] + "<br/>";
                } else {
                    content += "STB ID: <br/>";
                }
                
                // Add IP line (always present)
                if (localStorage['resiser_ip'] != undefined) {
                    content += "IP: " + localStorage['resiser_ip'] + "<br/>";
                } else {
                    content += "IP: <br/>";
                }
                
                // Add Model line (always present)
                if (model_stbname && model_stbname.includes("Model:")) {
                    const modelMatch = model_stbname.match(/Model: ([^<]+)/);
                    if (modelMatch) {
                        content += "Model: " + modelMatch[1] + "<br/>";
                    } else {
                        content += "Model: <br/>";
                    }
                } else {
                    content += "Model: <br/>";
                }
                
                // Add STB Name line (always present)
                if (model_stbname && model_stbname.includes("STB Name:")) {
                    const nameMatch = model_stbname.match(/STB Name: ([^<]+)/);
                    if (nameMatch) {
                        content += "STB Name: " + nameMatch[1] + "<br/>";
                    } else {
                        content += "STB Name: <br/>";
                    }
                } else {
                    content += "STB Name: <br/>";
                }
                
                // Don't update content if scanning is active to prevent flickering
                if (!isScanningActive) {
                    updateDebugContent(content);
                }
            }
            //============upload============================================================
            function showUploadProgress() {
                $('#degub-wrapper').hide();
                $('.loader-sc-text, .loader-bg, .loader-sc').show();
                $('.loader-rl-text').hide();
            }
            var update_timer_id = 0;
            var update_timer_max = 0;
            var update_timer_1c = 0;
            var update_timer_i = 0;
            var update__timer_show = false;
            //==========upgrade===========================================================
            function showUpdateProgress(fileSize) {
                $('.loader-sc-2-text, .loader-bg, .loader-sc-2').show();
                $('.loader-rl-text, .loader-sc-text, .loader-sc').hide();
                if (update_timer_id == 0) {
                    update_timer_max = 60 * fileSize / (8 * 1024 * 1024);
                    update_timer_1c = (100 / update_timer_max);
                    update_timer_id = setInterval(function () {
                        update_timer_i += 1;
                        show_update_progress_without_fps((update_timer_i * update_timer_1c));
                    }, 1000);
                }
            }
            var is_reload_show = false;
            //===========wait reboot=======================================================
            function showReloadProgress() {
                if (is_reload_show) return;
                is_reload_show = true;
                $('.loader-rl-text, .loader-bg, .loader-rl').show();
                $('.loader-sc-2-text, .loader-sc-2').hide();
                $('.loader-rl').width('0px');
                parent_width = $('.loader-rl').parent().width();
                added_width = parent_width * 0.05;
                var int_id = setInterval(function () {
                    width = parseFloat($('.loader-rl').width()) + added_width;
                    $('.loader-rl').width(width + 'px');
                }, 1000);
                setTimeout(function () {
                    clearInterval(int_id);
                    go_to_connect_page();
                }, 20000);
            }
            //===========================================================================
            function go_to_connect_page() {
                // location.href = '/html/popup_new.html'
                location.reload();
            }
            //===============send bin for update==========================================
            function sendBlobUpdate(blob_data) {
                console.log('sendBlobUpdate');
                $('.loader-bg-wrapper').show();
                showUploadProgress();
                var formData = new FormData();
                formData.append('file_upload', blob_data, 'images/' + model + '_flash_full.bin');
                var show_update_progress_without_t = false;

                function show_update_progress_without(t) {
                    show_update_progress_without_t = t;
                    if (t) {
                        // console.log('deleteEventListner');
                        deleteEventListner(1);
                    }
                }
                window.show_update_progress_without = show_update_progress_without;

                function show_update_progress_without_fps(proc) {
                    if (show_update_progress_without_t) {
                        // console.log('show progress without fps, %=', proc, new Date());
                        $('.loader-sc-2').width(proc + '%');
                    }
                    else {}
                    if (proc >= 100) {
                        clearInterval(update_timer_id);
                        showReloadProgress();
                    }
                }
                window.show_update_progress_without_fps = show_update_progress_without_fps;
                setEventListner(function (e) {
                    measure = JSON.parse(e.data);
                    if (measure.status_code != 'SYS_NOT_STARTED_ERR') {
                        if (measure.burn_progress != undefined && measure.burn_progress < 100) {
                            // console.log('burn_progress=', measure.burn_progress);
                            $('.loader-sc-2').width(measure.burn_progress + '%', new Date());
                            dog = 0;
                        }
                        if (measure.burn_progress != undefined && measure.burn_progress >= 100) {
                            console.log('burn_finished');
                            showReloadProgress();
                            dog = 0;
                        }
                    }
                });
                setTimeout(function () {
                    xhr = new XMLHttpRequest();
                    xhr.onreadystatechange = state => {
                            // console.log(xhr.status);
                        } // err handling
                    if (database_ver_stb == "02.01.02.01.01.06") {
                        xhr.open("POST", url_to_command('upgradeSoftware') + '&upgrade_mode=main', true);
                    }
                    else {
                        xhr.open("POST", url_to_command('upgradeSoftware') + '&upgrade_mode=all', true);
                    }
                    xhr.upload.onprogress = function (event) {
                        counter++;
                        dog = 0;
                        // console.log('Загружено на сервер ' + event.loaded + ' байт из ' + event.total + '=' + (event.loaded * 100 / event.total).toFixed(0) + '%', new Date());
                        localStorage['lastLoaded'] = event.loaded;
                        if (event.loaded >= event.total) {
                            showUpdateProgress(event.total);
                        }
                        if (event.total > 0) {
                            localStorage['lastLoadedPr'] = (event.loaded * 100 / event.total).toFixed(0);
                            $('.loader-sc').width((event.loaded * 100 / event.total).toFixed(0) + '%');
                        }
                    };
                    xhr.onload = function (e) {
                        console.log('uploading finish');
                    };
                    localStorage['lastLoaded'] = 0;
                    xhr.send(formData);
                    console.log('uploading start');
                }, 1000);
            }
            window.sendBlobUpdate = sendBlobUpdate;
            //=============================================================================
            /*
            function verCHECK() {
                if (localStorage['resiser_ip'] != '' && localStorage['resiser_ip'] != undefined) {
                    ip_addr = localStorage['resiser_ip'];
                    is_valid = false;
                    is_valid = true;
                    //????????????????????????????????????????????????????
                    //stop_event();
                    //????????????????????????????????????????????????????
                    $('body').removeClass('ip-checked-success').removeClass('input-error').addClass('ip-checked-start');
                    if (is_valid) {
                        $('.ip-wrapper').removeClass('active');
                        $('.ip_ok, .ip_cancel').hide();
                        fps_0_i = 0;
                        if (!$('body').removeClass('input-not-valid').hasClass('input-valid')) $('body').addClass('input-valid');
                        //   !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
                        ip_addr = fixArabicNumbers(ip_addr);
                        //
                        localStorage['resiser_ip'] = ip_addr;
                        //--------------------------
                        $('body').removeClass('ip-checked-success').removeClass('input-error').addClass('ip-checked-start');
                        if (localStorage['resiser_ip'] != undefined) {
                            console.log("ip input ok", localStorage['resiser_ip']);
                            $.ajax({
                                url: 'http://' + localStorage['resiser_ip'] + '/public?command=version',
                                method: 'get',
                                timeout: 1000,
                                complete: function (jqXHR, textStatus) {
                                    if (textStatus == 'success' && checkVersion(jqXHR.responseText)) {
                                        fps_0_i = 0;
                                        $('body').removeClass('ip-checked-start').removeClass('ip-checked-success').removeClass('input-valid').removeClass('input-error').removeClass('search-in-search-wrapper').addClass('ip-checked-success');
                                        console.log("version=success");
                                        //              start_event_list();
                                    }
                                    else {
                                        $('body').removeClass('input-valid').removeClass('search-in-search-wrapper').addClass('input-error');
                                        console.log("input ip send_ajax_again()");
                                        send_ajax_again();
                                    }
                                }
                            });
                        }
                        //------------------------
                    }
                    else {
                        $('body').removeClass('ip-checked-success').removeClass('input-error').removeClass('ip-checked-start').addClass('input-empty');
                    }
                }
            }
            */
            //--------------------------------------------------------------
            $('.ip_cancel').on('touch click', function (event) {
                $('.ip-wrapper').removeClass('active');
                $('.ip_ok, .ip_cancel').hide();
                if (localStorage['resiser_ip'] != undefined && localStorage['resiser_ip']) {
                    $('#ip_rec').val(localStorage['resiser_ip']);
                    if (!$('body').hasClass('input-valid')) $('body').removeClass('input-not-valid').addClass('input-valid');
                    $('body').removeClass('input-empty');
                    $('.ip_ok').trigger('click');
                }
            });
            $('input').on('focusout', function (event) {
                $('.ip_ok').trigger('click');
            });

            function stop_event() {
                if (evtSource != undefined && evtSource.close != undefined) {
                    evtSource.close();
                }
                event_start = false;
                clearInterval(eventTimerId);
                localStorage['fps_counter'] = 0;
            }
            //-------dhcp scanner-----------------------------------------------------
            DHCPInfo.getDHCPInfo(success, err);
            //----------ip scaner-------------------------------------------------
            function success(results) {
                console.log("DHCP Results:", JSON.stringify(results));
                //------------net checking-----------------------------------------------
                networkState = navigator.connection.type;
                states = {};
                states[Connection.UNKNOWN] = 'UNKNOWN Connection';
                states[Connection.ETHERNET] = 'ETHERNET Connection';
                states[Connection.WIFI] = 'WI-FI Connection';
                states[Connection.CELL_2G] = 'CELL 2G Connection';
                states[Connection.CELL_3G] = 'CELL 3G Connection';
                states[Connection.CELL_4G] = 'CELL 4G Connection';
                states[Connection.NONE] = 'OFFLINE';
                
                // Set the actual interface names (multiple interfaces)
                currentInterfaceName = getActiveInterfaces();
                
                // Don't update debug content here - let other functions handle the 7-line layout
                // updateDebugContent(states[networkState]);
                //-----------------------------------------------------------------------
                a1 = results;
                d1 = [];
                e1 = [];
                b1 = "";
                net_err = false;
                //console.log("ipnumbers.length = ", ipnumbers.length);
                console.log("DHCP Info - Gateway:", a1.gateway, "IP:", a1.ipaddr, "IPv6 count:", a1.Ipv6.length);
                console.log("IPv6 addresses:", JSON.stringify(a1.Ipv6));
			    a1.dns1 = fixArabicNumbers(a1.dns1);
                a1.dns2 = fixArabicNumbers(a1.dns2);
                a1.gateway = fixArabicNumbers(a1.gateway);
                a1.ipaddr = fixArabicNumbers(a1.ipaddr);
                a1.netmask = fixArabicNumbers(a1.netmask);
                if (a1.Ipv6.length != 0) {
                    // Check if we have a valid IP address (either from gateway or direct IP)
                    if (a1.ipaddr != "0.0.0.0") {
                        d1.push(a1.ipaddr);
                        request_ip = fixArabicNumbers(a1.ipaddr);
                        // Check if this looks like a hotspot IP (common hotspot ranges)
                        if (a1.ipaddr.startsWith("192.168.43.") || a1.ipaddr.startsWith("192.168.4.") || 
                            a1.ipaddr.startsWith("192.168.137.") || a1.ipaddr.startsWith("10.0.0.")) {
                            b1 += " Hotspot mode";
                        } else {
                            b1 += " Router mode";
                        }
                    }
                    else if (a1.gateway != "0.0.0.0") {
                        // Fallback: use gateway if IP is 0.0.0.0 but gateway is valid
                        d1.push(a1.gateway);
                        request_ip = fixArabicNumbers(a1.gateway);
                        b1 += " Gateway mode";
                    }
                    else {
                        // Fallback to IPv6 addresses
                        console.log("Using IPv6 fallback - processing", a1.Ipv6.length, "addresses");
                        for (var value of a1.Ipv6) {
                            c1 = Object.values(value);
                            console.log("Processing IPv6 value:", value, "c1:", c1);
                            if (c1[0] && (c1[0].slice(0, 8) == "192.168." || c1[0].slice(0, 3) == "10.")) {
                                console.log("Found valid IPv4 in IPv6 array:", c1[0]);
                                e1.push(c1[0]);
                                request_ip = fixArabicNumbers(c1[0]);
                            };
                        };
                        if (e1.length != 0) {
                            b1 += " AP mode";
                            console.log("AP mode detected with IP:", request_ip);
                        } else {
                            console.log("No valid IPv4 addresses found in IPv6 array");
                        }
                    }
                    
                    if ((e1.length == 0) && (d1.length == 0)) {
                        b1 = "</br>Switch On AP or Connect WI-FI";
                        net_err = true;
                        console.log("Network error: No valid IP found. d1.length:", d1.length, "e1.length:", e1.length);
                    } else {
                        console.log("Network OK: d1.length:", d1.length, "e1.length:", e1.length, "request_ip:", request_ip);
                    }
                }
                else {
                    b1 = "</br>Switch On AP or Connect WI-FI";
                    net_err = true;
                }
                //console.log(d1);
                //console.log(e1);
                //console.log(b1);
                netstatus_show();
                if (net_err == false) {
                    // Color will be handled by updateDebugContent
                    //console.log("network is ready to work");
                    if (localStorage['resiser_ip'] != undefined) {
                        if (localStorage['resiser_ip'].slice(0, (1 + localStorage['resiser_ip'].lastIndexOf("."))) == request_ip.slice(0, (1 + request_ip.lastIndexOf(".")))) {
                            //console.log(localStorage['resiser_ip'], request_ip);
                            //console.log("old ip and new ip mask are SAME --> will connect");
                            search_on = false;
                            if (discovering_mode == true) search_on = true;
                            //discovering_mode = true; //false;
                            //   location.reload();
                            //   return
                        }
                        else {
                            //console.log(localStorage['resiser_ip'], request_ip);
                            localStorage.removeItem('resiser_ip');
                            //console.log(localStorage['resiser_ip'], request_ip);
                            //console.log("old ip and new ip mask is not same --> will discovering")
                            search_on = true;
                            //   console.log(localStorage['resiser_ip'].slice(1 + localStorage['resiser_ip'].lastIndexOf("."), localStorage['resiser_ip'].length));
                            //   console.log(request_ip.slice(0, (1 + request_ip.lastIndexOf("."))));
                            localStorage.removeItem('resiser_ip');
                            //      $('body').removeClass('ip-checked-success');
                            //      for (i = 0; i < ipnumbers.length; i++) {
                            //         $('#results tr:last-child').remove();
                            //     }
                            $('#results').hide;
                            ipnumbers = [];
                            location.reload();
                            return
                        }
                    }
                    else {
                        //console.log(localStorage['resiser_ip'], request_ip);
                        //console.log("old ip is undefined --> will discovering")
                        search_on = true;
                    }
                    netstatus_show();
                    //------------------------------------------------------
                    if (search_on == true) {
                        //console.log("ready for discovering")
                        //request_ip = request_ip.slice(0, (1 + request_ip.lastIndexOf(".")));
                        request_ip = fixArabicNumbers(request_ip.slice(0, (1 + request_ip.lastIndexOf("."))));
                        //console.log(request_ip);
                        var request_path = '/public?command=version';
                        //console.log("scaner path = ", request_ip + 'XXX' + request_path);
                        //---------------------------------------------------
                        function handle_error() {
                            //console.log("err", obj);
                            return -1;
                        }
                        //if (typeof getURL == 'undefined') {
                        var getURL = function (url, callback, i_gurl) // url, user_calback_pointer
                            {
                                if (!url) throw 'No URL for getURL';
                                //  !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!1
                                url = fixArabicNumbers(url);
                                //
                                try {
                                    if (typeof callback.operationComplete == 'function') {
                                        callback = callback.operationComplete;
                                    }
                                }
                                catch (e) {
                                    //console.log("e1", e);
                                }
                                if (typeof callback != 'function') {
                                    throw 'No callback function for getURL';
                                }
                                var http_request = null;
                                if (typeof XMLHttpRequest != 'undefined') {
                                    http_request = new XMLHttpRequest();
                                    http_request.timeout = 3000;
                                }
                                else if (typeof ActiveXObject != 'undefined') {
                                    try {
                                        http_request = new ActiveXObject('Msxml2.XMLHTTP');
                                    }
                                    catch (e) {
                                        //console.log("e2", e);
                                        try {
                                            http_request = new ActiveXObject('Microsoft.XMLHTTP');
                                        }
                                        catch (e) {
                                            //console.log("e3", e);
                                        }
                                    }
                                }
                                if (!http_request) {
                                    throw 'Both getURL and XMLHttpRequest are undefined';
                                }
                                http_request.number = i_gurl;
                                // создаём пару новых атрибутов для http_request
                                // и запоминаем в них кое-что
                                //    http_request.address = request_ip;
                                http_request.address = fixArabicNumbers(request_ip);
                                http_request.onreadystatechange = function () {
                                    //   if (http_request.readyState == 2) {
                                    //       rs_flag = 0; // сбрасываем флаг, что запрос выполняется
                                    //   }
                                    if (http_request.readyState == 4) {
                                        callback({
                                            success: true,
                                            content: http_request.responseText,
                                            contentType: http_request.getResponseHeader("Content-Type"),
                                            status: http_request.status,
                                            number: http_request.number,
                                            address: http_request.address
                                        });
                                    }
                                }
                                http_request.open('GET', url, true);
                                http_request.send(null); // отправляем запрос
                                //console.log(url);
                            }
                            //}
                        function sendTop(i_sendtop) {
                            $('#del').hide();
                            if (request_url) {
                                getURL(request_url, plot_data, i_sendtop);
                            }
                            else {
                                //console.log("b", b);
                                handle_error();
                            }
                        }
                        //XHR finished loading: (stb answer)
                        //net::ERR_FAILED  (Failed to load resource --- 192.168.100.1)
                        //net::ERR_CONNECTION_REFUSED (legacy device)
                        //net::ERR_CONNECTION_TIMED_OUT (no device)
                        //net::ERR_ADDRESS_INVALID (192.168.100.255)
                        //net::ERR_EMPTY_RESPONSE (box not answered)
                        //net::ERR_INTERNET_DISCONNECTED
                        //net::ERR_NAME_NOT_RESOLVED
                        //-------------- network info status table--------------------------------
                        function plot_data(obj) {
                            if (!obj.success) return handle_error();
                            // getURL failed to get data
                            //if (!obj.content) return handle_error();
                            // getURL get empty data, IE problem
                            //console.log(obj);
                            if (search_on == false) {
                                rs_flag = 1;
                                clearInterval(discovery_send_timer); // выключаем таймер
                                isScanningActive = false; // Clear scanning flag
                                $('.loader-ip-text, .loader-ip, .loader-bg, .loader-bg-wrapper, #results, .wrapper-categories, #playlist-wrapper, .wrapper-group, .download-wrapper').hide();
                                location.reload();
                                return
                            }
                            //-------- box detected -----------------------------------------
                            if ((obj.content != "") && (obj.contentType == "application/json")) {
                                //console.log(JSON.parse(obj.content));
                                //----------check up updates / progress bar output--------------
                                for (const el of ipnumbers) {
                                    if (el == obj.number) { //check up ip number for already detected
                                        if (b > 254) b = 254;
                                        //   if (b > 255) b = 255;
                                        $('.loader-ip-text, .loader-ip, .loader-bg, .loader-bg-wrapper').show();
                                        $('.wrapper-categories, #playlist-wrapper, .wrapper-group, .download-wrapper, .update-div').hide();
                                        $('.loader-ip').width((b / 254) * 100 + '%');
                                        //  console.log("found again", b); //1 2 3....252 253 (253 checks)
                                        b++;
                                        if (document.querySelector('input[name="boxname"]:checked') != null) {
                                            boxserial = document.querySelector('input[name="boxname"]:checked').value;
                                            boxip = obj.address + document.querySelector('input[name="boxname"]:checked').getAttribute('id');
                                            localStorage['resiser_ip'] = boxip;
                                            localStorage['resiser_ip_end'] = boxip.slice(1 + boxip.lastIndexOf("."), boxip.length);
                                            // console.log(boxserial, boxip);
                                            localStorage['boxserial'] = boxserial;
                                            netstatus_show();
                                        }
                                        else if ((ipnumbers.length > 0) && (localStorage['boxserial'] != undefined) && (document.querySelector('input[value="' + localStorage['boxserial'] + '"]') != null)) {
                                            document.querySelector('input[value="' + localStorage['boxserial'] + '"]').checked = true;
                                            boxip = obj.address + document.querySelector('input[name="boxname"]:checked').getAttribute('id');
                                            localStorage['resiser_ip'] = boxip;
                                            localStorage['resiser_ip_end'] = boxip.slice(1 + boxip.lastIndexOf("."), boxip.length);
                                            // console.log("boxserial=", boxserial);
                                            // console.log("localStorage['boxserial']=", localStorage['boxserial']);
                                            // console.log("sn has :", localStorage['boxserial'].includes(":"));
                                            if ((localStorage['boxserial'] == boxserial) && (localStorage['boxserial'].includes(":") == true)) {
                                                location.reload();
                                                return
                                            }
                                            boxserial = localStorage['boxserial'];
                                            //  console.log(boxserial, boxip);
                                            netstatus_show();
                                        }
                                        if (b == 255) {
                                            // if (b == 256) {
                                            DHCPInfo.getDHCPInfo(success, err)
                                        }
                                        return
                                    }
                                }
                                //-------------store detected id/ip/status------------------------
                                ipnumbers.push(obj.number);
                                // console.log(ipnumbers.length, ipnumbers.toString());
                                if (JSON.parse(obj.content).serial == undefined) {
                                    sn = [resolveMLStringId('start_page_31')]; //Requires upgrade
                                }
                                else {
                                    sn = JSON.parse(obj.content).serial;
                                    sn = sn.slice(0, 4) + ":" + sn.slice(4, 8) + ":" + sn.slice(8, 12) + ":" + sn.slice(12, 16);
                                }
                                // console.log("sn: ", sn);
                                //--------------create results table------------------------------
                                $('#results').show();
                                var table = document.getElementById('results'); //берем таблицу
                                tr = table.appendChild(document.createElement('tr'));
                                td = tr.appendChild(document.createElement('td'));
                                td.innerHTML = '<input type="radio" name="boxname" value="' + sn + '" id="' + obj.number + '"><span class="chk"></span>';
                                td = tr.appendChild(document.createElement('td'));
                                td = td.appendChild(document.createElement('label'));
                                td.setAttribute('for', obj.number);
                                td.innerHTML = sn + '<br>' + obj.address + obj.number + '<br>' + JSON.parse(obj.content).stb_name;
                                td = tr.appendChild(document.createElement('td'));
                                td = td.appendChild(document.createElement('label'));
                                td.setAttribute('for', obj.number);
                                //td.innerHTML = obj.address + obj.number + '<br>'; // пишем в неё url
                                if (JSON.parse(obj.content).ret_code == "NO_ERR") {
                                    if (JSON.parse(obj.content).version.web_api == "1.17") {
                                        if (JSON.parse(obj.content).streaming_channel == "false") {
                                            if (JSON.parse(obj.content).events == "false") {
                                                td.innerHTML += "<span style='color: #37b449;'>Ready</span>";
                                            }
                                            else {
                                                if ((localStorage['stb_id'] != undefined) && (localStorage['stb_id'] == JSON.parse(obj.content).serial)) {
                                                    td.innerHTML += "<span style='color: #37b449;'>Connected</span>";
                                                }
                                                else {
                                                    td.innerHTML += "<span style='color: #e30613;'>APP User</span>";
                                                }
                                            }
                                        }
                                        else {
                                            td.innerHTML += "<span style='color: #e30613;'>IPTV User</span>";
                                        }
                                    }
                                    else {
                                        td.innerHTML += "<span style='color: #37b449;'>Ready</span>";
                                    }
                                }
                                else {
                                    if (JSON.parse(obj.content).ret_code == "KEY_PRESSED_ERR") {
                                        td.innerHTML += "<span style='color: #e30613;'>TV User</span>";
                                    }
                                    else {
                                        td.innerHTML += "<span style='color: #e30613;'>APP User</span>";
                                    }
                                }
                            }
                            //-----------------------------------
                            if (b > 254) b = 254;
                            //    if (b > 255) b = 255;
                            $('.loader-ip-text, .loader-ip, .loader-bg, .loader-bg-wrapper').show();
                            $('.loader-ip').width((b / 254) * 100 + '%');
                            //    console.log("first run ", b); //1 2 3....252 253 (253 checks)
                            b++;
                            if (document.querySelector('input[name="boxname"]:checked') != null) {
                                boxserial = document.querySelector('input[name="boxname"]:checked').value;
                                //    boxip = obj.address + document.querySelector('input[name="boxname"]:checked').getAttribute('id');
                                boxip = fixArabicNumbers(obj.address + document.querySelector('input[name="boxname"]:checked').getAttribute('id'));
                                //   console.log(boxserial, boxip);
                                localStorage['resiser_ip'] = boxip;
                                localStorage['resiser_ip_end'] = boxip.slice(1 + boxip.lastIndexOf("."), boxip.length);
                                localStorage['boxserial'] = boxserial;
                                netstatus_show();
                            }
                            else if ((ipnumbers.length > 0) && (localStorage['boxserial'] != undefined) && (document.querySelector('input[value="' + localStorage['boxserial'] + '"]') != null)) {
                                document.querySelector('input[value="' + localStorage['boxserial'] + '"]').checked = true;
                                //boxip = obj.address + document.querySelector('input[name="boxname"]:checked').getAttribute('id');
                                boxip = fixArabicNumbers(obj.address + document.querySelector('input[name="boxname"]:checked').getAttribute('id'));
                                localStorage['resiser_ip'] = boxip;
                                localStorage['resiser_ip_end'] = boxip.slice(1 + boxip.lastIndexOf("."), boxip.length);
                                //  console.log("boxserial=", boxserial);
                                //  console.log("localStorage['boxserial']=", localStorage['boxserial']);
                                //  console.log("sn has :", localStorage['boxserial'].includes(":"));
                                if ((localStorage['boxserial'] == boxserial) && (localStorage['boxserial'].includes(":") == true)) {
                                    console.log("(localStorage['boxserial'].includes(':') == true)---reload")
                                    location.reload();
                                    return
                                }
                                boxserial = localStorage['boxserial'];
                                //  console.log(boxserial, boxip);
                                netstatus_show();
                            }
                            if (b == 255) {
                                // if (b == 256) {
                                //search();
                                // console.log('b == 255, dhcp call');
                                DHCPInfo.getDHCPInfo(success, err);
                            }
                        }
                        //-------------------------------------------------
                        i = 0; // start address = i+1
                        b = 1;
                        rs_flag = 0; // request started flag
                        var search = function () {
                            if ((i == 0) && (rs_flag == 0) && localStorage['resiser_ip_end'] != undefined) {
                                i = localStorage['resiser_ip_end'];
                                request_url = 'http://' + request_ip + i.toString() + request_path;
                                // console.log("sending before all =", i);
                                sendTop(i); // вызываем функцию sendTop
                                i = 0;
                                setTimeout(function () {}, 200);
                            }
                            if ((rs_flag == 0) && (i < 254)) {
                                i++; // увеличиваем i, формируем url
                                request_url = 'http://' + request_ip + i.toString() + request_path;
                                
                                // Calculate progress percentage
                                const progress = Math.round((i / 254) * 100);
                                
                                // Get current interface name with mode
                                const interfaceDisplayName = (states[networkState] || 'Unknown Interface') + b2;
                                
                                // Update debug content with interface and progress
                                const currentIP = request_ip + i.toString();
                                // Always show all 7 lines to prevent content shifting
                                let debugContent = `${interfaceDisplayName}<br/>Scanning IP: ${currentIP}<br/>Interface: ${currentInterfaceName}<br/>`;
                                
                                // Add STB ID line (always present)
                                if (localStorage['boxserial'] != undefined) {
                                    debugContent += "STB ID: " + localStorage['boxserial'] + "<br/>";
                                } else {
                                    debugContent += "STB ID: <br/>";
                                }
                                
                                // Add IP line (always present)
                                if (localStorage['resiser_ip'] != undefined) {
                                    debugContent += "IP: " + localStorage['resiser_ip'] + "<br/>";
                                } else {
                                    debugContent += "IP: <br/>";
                                }
                                
                                // Add Model line (always present)
                                if (model_stbname && model_stbname.includes("Model:")) {
                                    const modelMatch = model_stbname.match(/Model: ([^<]+)/);
                                    if (modelMatch) {
                                        debugContent += "Model: " + modelMatch[1] + "<br/>";
                                    } else {
                                        debugContent += "Model: <br/>";
                                    }
                                } else {
                                    debugContent += "Model: <br/>";
                                }
                                
                                // Add STB Name line (always present)
                                if (model_stbname && model_stbname.includes("STB Name:")) {
                                    const nameMatch = model_stbname.match(/STB Name: ([^<]+)/);
                                    if (nameMatch) {
                                        debugContent += "STB Name: " + nameMatch[1] + "<br/>";
                                    } else {
                                        debugContent += "STB Name: <br/>";
                                    }
                                } else {
                                    debugContent += "STB Name: <br/>";
                                }
                                
                                updateDebugContent(debugContent);
                                
                                // Update progress bar
                                $('.progress-fill').css('width', progress + '%');
                                $('.progress-text').text(progress + '%');
                                
                                //    console.log("sending=", i);
                                sendTop(i); // вызываем функцию sendTop
                            }
                            if (i == 254) // если опросили все адреса
                            {
                                rs_flag = 1;
                                clearInterval(discovery_send_timer); // выключаем таймер
                                isScanningActive = false; // Clear scanning flag
                                
                                // Update debug content when scanning is complete
                                const interfaceDisplayName = (states[networkState] || 'Unknown Interface') + b2;
                                // Always show all 7 lines to prevent content shifting
                                let debugContent = `${interfaceDisplayName}<br/>Scan Complete!<br/>Interface: ${currentInterfaceName}<br/>`;
                                
                                // Add STB ID line (always present)
                                if (localStorage['boxserial'] != undefined) {
                                    debugContent += "STB ID: " + localStorage['boxserial'] + "<br/>";
                                } else {
                                    debugContent += "STB ID: <br/>";
                                }
                                
                                // Add IP line (always present)
                                if (localStorage['resiser_ip'] != undefined) {
                                    debugContent += "IP: " + localStorage['resiser_ip'] + "<br/>";
                                } else {
                                    debugContent += "IP: <br/>";
                                }
                                
                                // Add Model line (always present)
                                if (model_stbname && model_stbname.includes("Model:")) {
                                    const modelMatch = model_stbname.match(/Model: ([^<]+)/);
                                    if (modelMatch) {
                                        debugContent += "Model: " + modelMatch[1] + "<br/>";
                                    } else {
                                        debugContent += "Model: <br/>";
                                    }
                                } else {
                                    debugContent += "Model: <br/>";
                                }
                                
                                // Add STB Name line (always present)
                                if (model_stbname && model_stbname.includes("STB Name:")) {
                                    const nameMatch = model_stbname.match(/STB Name: ([^<]+)/);
                                    if (nameMatch) {
                                        debugContent += "STB Name: " + nameMatch[1] + "<br/>";
                                    } else {
                                        debugContent += "STB Name: <br/>";
                                    }
                                } else {
                                    debugContent += "STB Name: <br/>";
                                }
                                
                                updateDebugContent(debugContent);
                                
                                // Update progress bar to 100%
                                $('.progress-fill').css('width', '100%');
                                $('.progress-text').text('100%');
                                
                                //  console.log("stop sending");
                            }
                            //      if (net_err == true) {
                            //          rs_flag = 1;
                            //          clearInterval(discovery_send_timer); // выключаем таймер
                            //          console.log("stop sending");
                            //          location.reload();
                            //          return
                            //      }
                        };
                        //--------------- scan autostart -----------------------
                        console.log("discovering starts");
                        $('.search_icon').attr('src', exit);
                        $('#debug, #row_msg, .update-div, .wrapper-categories, #playlist-wrapper, .wrapper-group, .download-wrapper').hide();
                        $('#debug1').show();
                        clearInterval(pucker);
                        clearInterval(fps_monitor);
                        stop_event();
                        
                        // Show initial scanning status
                        const interfaceDisplayName = (states[networkState] || 'Unknown Interface') + b2;
                        const initialContent = `${interfaceDisplayName}<br/><br/>Interface: ${currentInterfaceName}`;
                        updateDebugContent(initialContent);
                        
                        // Show progress bar
                        $('#scan-progress').show();
                        $('.progress-fill').css('width', '0%');
                        $('.progress-text').text('0%');
                        
                        //clearTimeout(maskchecker);
                        isScanningActive = true; // Set scanning flag
                        var discovery_send_timer = setInterval(search, 60);
                    }
                    //-----------------------------------------------------------
                }
                else {
                    // Color will be handled by updateDebugContent
                    console.log("network error. stop operations. waiting ready");
                    localStorage.removeItem('resiser_ip');
                    //  console.log(localStorage['resiser_ip'], request_ip);
                    //  console.log("old ip is undefined --> will discovering, after network ready");
                    //  console.log("network err --> wait network ready/ ipnumbers.length", ipnumbers.length);
                    search_on = false;
                    discovering_mode = true;
                    rs_flag = 1;
                    clearInterval(discovery_send_timer); // выключаем таймер
                    event_stop = true;
                    $('body').removeClass('ip-checked-success');
                    //    for (i = 0; i < ipnumbers.length; i++) {
                    //       $('#results tr:last-child').remove();
                    //    }
                    $('#results, #debug, .loader-ip-text, .loader-ip, .loader-bg, .loader-bg-wrapper').hide();
                    $('#debug1').show();
                    //   console.log('debug hide on network waiting ready');
                    ipnumbers = [];
                    clearInterval(fps_monitor);
                    clearInterval(pucker);
                    stop_event();
                    setTimeout(function () {
                        DHCPInfo.getDHCPInfo(success, err)
                    }, 1000);
                }
                //console.log(JSON.stringify(results));
                //----------select id and exit---------------------------
                $('.search_icon').on('click touch', function (event) {
                    $('body').removeClass('ip-checked-success');
                    //    $('.box-name, .search-done-wrapper, .search-error-wrapper, .search-in-search-wrapper').addClass('hide-me');
                    ipnumbers = [];
                    if ($('.search_icon').attr('src') == exit) {
                        $('.search_icon').attr('src', scan)
                        discovering_mode = false;
                        search_on == false;
                        rs_flag = 1;
                        //maskchecker;
                        clearInterval(discovery_send_timer); // выключаем таймер
                        $('.loader-ip-text, .loader-ip, .loader-bg, .loader-bg-wrapper').hide();
                        //   console.log("table = click touch", "search_on = " + search_on);
                        location.reload();
                        return
                    }
                    else {
                        $('.search_icon').attr('src', exit);
                        $('.wrapper-group, .wrapper-categories, #playlist-wrapper, #row_msg, #debug').hide();
                        //   console.log('debug hide on click icon');
                        $('#connect_status').show();
                        clearInterval(fps_monitor);
                        clearInterval(pucker);
                        stop_event();
                        search_on = true;
                        event_stop = true;
                        discovering_mode = true;
                        //clearInterval(maskchecker)
                        stop_event();
                        //    localStorage.removeItem('resiser_ip');
                        //    console.log("table = click touch", "search_on = " + search_on);
                        DHCPInfo.getDHCPInfo(success, err);
                    }
                    event.preventDefault();
                    return false;
                });
                //--------------------------------------------------------------------
                $('#results').on('click touch', function (event) {
                    $('body').removeClass('ip-checked-success');
                    ipnumbers = [];
                    if (search_on == true) {
                        //  console.log(document.querySelector('input[name="boxname"]:checked').value);
                        //  console.log(request_ip + document.querySelector('input[name="boxname"]:checked').getAttribute('id'));
                        //localStorage['resiser_ip'] = request_ip + document.querySelector('input[name="boxname"]:checked').getAttribute('id');
                        localStorage['resiser_ip'] = fixArabicNumbers(request_ip + document.querySelector('input[name="boxname"]:checked').getAttribute('id'));
                        //localStorage['resiser_ip_end'] = document.querySelector('input[name="boxname"]:checked').getAttribute('id');
                        localStorage['resiser_ip_end'] = fixArabicNumbers(document.querySelector('input[name="boxname"]:checked').getAttribute('id'))
                        localStorage['boxserial'] = document.querySelector('input[name="boxname"]:checked').value;
                        discovering_mode = false;
                        search_on == false;
                        rs_flag = 1;
                        //maskchecker;
                        clearInterval(discovery_send_timer); // выключаем таймер
                        $('.loader-ip-text, .loader-ip, .loader-bg, .loader-bg-wrapper, #results').hide();
                        //   console.log("table = click touch", "search_on = " + search_on);
                        //     console.log("restart page")
                        location.reload();
                        return
                    }
                    event.preventDefault();
                    return false;
                });
            }
            //-------------------------------------------------------
            function err(e) {
                updateDebugContent(states[networkState] + "</br>" + JSON.stringify(e) + "</br>", "#e30613");
                //document.getElementById("debug2").innerHTML = JSON.stringify(results) + "</br>";
                //  console.log("DHCP ERROR. System stopped. ", JSON.stringify(e));
            };
            //--------------------------------------------------------------------------
            function netstatus_show() {
                // Don't update content if scanning is active to prevent flickering
                if (isScanningActive) {
                    return;
                }
                
                // Always show all 7 lines to prevent content shifting
                let content = states[networkState] + b1 + "</br>";
                content += "<br/>"; // Line 2: Empty status
                content += "Interface: " + currentInterfaceName + "<br/>"; // Line 3: Interface name
                
                // Add STB ID line (always present)
                if (localStorage['boxserial'] != undefined) {
                    content += "STB ID: " + localStorage['boxserial'] + "<br/>";
                } else {
                    content += "STB ID: <br/>";
                }
                
                // Add IP line (always present)
                if (localStorage['resiser_ip'] != undefined) {
                    content += "IP: " + localStorage['resiser_ip'] + "<br/>";
                } else {
                    content += "IP: <br/>";
                }
                
                // Add Model line (always present)
                if (model_stbname && model_stbname.includes("Model:")) {
                    const modelMatch = model_stbname.match(/Model: ([^<]+)/);
                    if (modelMatch) {
                        content += "Model: " + modelMatch[1] + "<br/>";
                    } else {
                        content += "Model: <br/>";
                    }
                } else {
                    content += "Model: <br/>";
                }
                
                // Add STB Name line (always present)
                if (model_stbname && model_stbname.includes("STB Name:")) {
                    const nameMatch = model_stbname.match(/STB Name: ([^<]+)/);
                    if (nameMatch) {
                        content += "STB Name: " + nameMatch[1] + "<br/>";
                    } else {
                        content += "STB Name: <br/>";
                    }
                } else {
                    content += "STB Name: <br/>";
                }
                
                updateDebugContent(content);
            }
            //=================sendComandToResiver=====================================
            function sendComandToResiver(comand, ajaxType, data, onComplete, timeout) {
                if (localStorage['resiser_ip'] != undefined) {
                    // console.log(comand, "sendComandToResiver(comand, ajaxType, data, onComplete, timeout)", localStorage['resiser_ip']);
                    resiver_url_ = url_to_command(comand);
                    if (timeout == undefined) timeout = 5000;
                    if (onComplete == undefined) onComplete = function (jqXHR, textStatus) {
                        if (textStatus == 'success') {
                            resp = JSON.parse(jqXHR.responseText);
                            if (resp.ret_code == 'NO_ERR') {}
                            else {}
                        }
                        else {}
                    };
                    $.ajax({
                        url: resiver_url_,
                        method: ajaxType.toLocaleUpperCase(),
                        data: data,
                        timeout: timeout,
                        complete: onComplete
                    });
                }
            }
            window.sendComandToResiver = sendComandToResiver;
            //------------getConfig----returnGroupes----------------------------------------
            function setEvent_CFG() {
                var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                    // console.log("cfg, groupes");
                    var resiverSettings = {};
                    // console.log('getConfig');
                    var box_read = sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                        if (jqXHR.responseText == undefined) {
                            // console.log(jqXHR.responseText, "getConfig failed");
                            //   location.reload();
                            return
                        }
                        resiverSettings_ = JSON.parse(jqXHR.responseText);
                        // console.log(resiverSettings_);
                        $.extend(true, resiverSettings, resiverSettings_);
                        // console.log("merge get config", resiverSettings);
                        sendComandToResiver('returnGroupes', 'get', {}, function (jqXHR) {
                            js_ = JSON.parse(jqXHR.responseText);
                            //console.log(js_.groupes.length, js_);
                            $('#play-list').children().remove();
                            js_.groupes.forEach(function (el, id) {
                                // console.log('el=', el, 'id', id);
                                if (el[0][0] == '.') el[0] = el[0].substring(1, el[0].length);
                                $('#play-list').append('<option value="' + el[1] + '">' + el[0] + '</option>');
                            });
                            if (js_.groupes.length > +localStorage['last_playlist']) {
                                $('#play-list').prop('selectedIndex', +localStorage['last_playlist']);
                            }
                            else {
                                localStorage['playlist'] = 0;
                                localStorage['last_category'] = 0;
                            }
                            $('#play-list').trigger('change');
                        });
                    });
                });
            }
            window.setEvent_CFG = setEvent_CFG;
            //--------------------playlists output------------------------------------------
            $('#play-list').on('change', function (event) {
                $('#playlist-wrapper').children().remove();
                //console.log('$(this)=', $(this), 'val=', $(this).val(), 'selectedIndex=', $(this).prop('selectedIndex'));
                //    if ($(this).prop('selectedIndex') == -1) $(this).prop('selectedIndex') = 0;
                console.log(+localStorage['last_playlist'], $(this).prop('selectedIndex'));
                if (+localStorage['last_playlist'] != $(this).prop('selectedIndex')) localStorage['last_category'] = 0;
                localStorage['last_playlist'] = $(this).prop('selectedIndex');
                channels_is_exists($(this).val());
            });
            //------------create playlists and groupes----------------------------------
            var channels_sorted_file = satposonid;
            var lines = [];

            function channels_is_exists(link) {
                console.log("channels_is_exists(link)")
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
                            //   console.log(groups_displayed_position);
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
                                            if ((el.dvb_type == "DVBS" && el.dvb_type == next_line_dvb_type && el.sat_pos == next_line_sat_pos && el.onids[n].onid == next_line_onid) || (el.dvb_type == "DVBT" && el.dvb_type == next_line_dvb_type && el.onids[n].onid == next_line_onid) || (el.dvb_type == "DVBC" && el.dvb_type == next_line_dvb_type && el.onids[n].onid == next_line_onid)) {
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
                            //  console.log('have_groups=', have_groups);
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
                                            if ((el.dvb_type == "DVBS" && el.dvb_type == next_line_dvb_type && el.sat_pos == next_line_sat_pos && el.onids[n].onid == next_line_onid) || (el.dvb_type == "DVBT" && el.dvb_type == next_line_dvb_type && el.onids[n].onid == next_line_onid) || (el.dvb_type == "DVBC" && el.dvb_type == next_line_dvb_type && el.onids[n].onid == next_line_onid)) {
                                                for (key in el.onids[n].groups) {
                                                    // console.log(el.onids[n].groups[key].sids.indexOf(next_line_sid), el.onids[n].groups[key].sids);
                                                    if (el.onids[n].groups[key].sids.indexOf(next_line_sid) > -1) {
                                                        groups_displayed_position[el.onids[n].groups[key]['group-title']] = key;
                                                        //  console.log(groups_displayed_position, key);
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
                            //console.log(groups_displayed_position);
                            //  console.log(lines, lines_new);
                            lines = lines_new;
                            //  console.log("lines.length = ", lines.length);
                            $('.wrapper-group').show();
                            /*
                            cordova.getAppVersion.getAppName(function (version) {
                                console.log(version);
                            });
                            cordova.getAppVersion.getPackageName(function (version) {
                                console.log(version);
                            });
                            cordova.getAppVersion.getVersionNumber(function (version) {
                                console.log(version);
                            });
                            cordova.getAppVersion.getVersionCode(function (version) {
                                console.log(version);
                            });
                            */
                            if (lines.length > 2) {
                                //--------------------------
                                $('.download-wrapper, #playlist-wrapper').show();
                                cordova.plugins.fileOpener2.appIsInstalled('ru.iptvremote.android.iptv.pro', {
                                    success: function (res) {
                                        if (res.status === 0) {
                                            console.log('iptv.pro not installed');
                                            cordova.plugins.fileOpener2.appIsInstalled('ru.iptvremote.android.iptv', {
                                                success: function (res) {
                                                    if (res.status === 0) {
                                                        console.log('iptv not installed');
                                                        //---------------------------------
                                                        $('.play-button').text(resolveMLStringId('start_page_33')).addClass('downloader').removeClass('player');
                                                    }
                                                    else {
                                                        console.log('installed iptv');
                                                        $('.play-button').text(resolveMLStringId('start_page_27')).removeClass('downloader').addClass('player');
                                                    }
                                                }
                                            });
                                        }
                                        else {
                                            $('.play-button').text(resolveMLStringId('start_page_27')).removeClass('downloader').addClass('player');
                                        }
                                    }
                                });
                                //-------------------------------groups_displayed_position?????----
                                playlist = link.replace(/^\./, '').replace(/_ID_\d+/, '');
                                play_list_show(lines, groups_infos, have_groups);
                                write_file(playlist);
                            }
                            else {
                                $('#play-list').children().remove();
                                $('#play-list').append('<option value="No Channels">' + resolveMLStringId('menu_19') + '</option>');
                            }
                        }
                    };
                    oReq.send(null);
                }
            }
            //---------------------playlists show-------------------------------------
            function play_list_show(play_list, groups_infos, have_groups) {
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
                                    //   console.log(added_group);
                                    val = val.replace(/"/g, '');
                                    ind_ = groups.indexOf(val);
                                    //     console.log(val, ind_);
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
                        lg = channel_title[0].split('tvg-logo="');
                        lg = lg[1].split('"');
                        lg = lg[0];
                        //console.log('line=', line, "channel_title=", channel_title, "lg=", lg);
                        channel_title = channel_title[channel_title.length - 1];
                        if (groups_channels[group_id] == undefined) groups_channels[group_id] = [];
                        if (group_id != 0) {
                            groups_channels[0].push({
                                title: channel_title.trim(),
                                url: next_line,
                                pic: lg
                            });
                        }
                        else {
                            others.push({
                                title: channel_title.trim(),
                                url: next_line,
                                pic: lg
                            });
                            console.log("others.push=", others);
                        }
                        groups_channels[group_id].push({
                            title: channel_title.trim(),
                            url: next_line,
                            pic: lg
                        });
                    }
                }
                //------- show categories in playlists---------------------------------
                grp = groups.toString();
                console.log('grp=', grp, 'others=', grp.includes(resolveMLStringId('js_translate_5')));
                console.log("groups_channels=", groups_channels, "groups=", groups, 'groups_infos=', groups_infos);
                show_arr = [];
                groups.forEach((element, index) => {
                    show_arr[index] = {
                        k: element,
                        id: index
                    };
                })
                console.log('show_arr=', show_arr);
                if (localStorage['style'] == 'tabs') {
                    //--------вкладки---------------------------------------------
                    div1 = document.createElement('div');
                    $(div1).addClass('slider');
                    div = document.createElement('div');
                    $(div).prop('id', 'tabs').attr('id', 'tabs').addClass('slider-list');
                    //console.log(show_arr.length, "show_arr = ", show_arr);
                    if (show_arr.length < 2) {
                        $('.wrapper-categories').hide();
                    }
                    else {
                        $('.wrapper-categories').show();
                        ul = "";
                        for (i in show_arr) {
                            ul += '<option value="' + show_arr[i].id + '">' + show_arr[i].k + '</option>';
                        }
                        $('#headers').append(ul);
                    }
                    div_ = document.createElement('div');
                    $(div_).prop('id', 'slides').attr('id', 'slides').addClass('slider-for').addClass('slider-track');
                    //console.log('groups_channels before push=', groups_channels);
                    for (j in groups_channels) {
                        for (i in groups_channels[j]) {
                            if (groups_channels[j][i].title.slice(0, 1) == "*") {
                                groups_channels[j][i].title = groups_channels[j][i].title.slice(1);
                                groups_channels[j][i].scramled = "$";
                            }
                            else {
                                groups_channels[j][i].scramled = "";;
                            }
                            groups_channels[j][i].title += "   ";
                            groups_channels[j][i] = JSON.stringify(groups_channels[j][i]);
                        }
                    };
                    //console.log('groups_channels before sort=', groups_channels);
                    //console.log(localStorage['mlrLangInUse'].slice(0, 2).toLowerCase());
                    for (j in groups_channels) {
                        //groups_channels[j].sort();
                        groups_channels[j].sort(new Intl.Collator(localStorage['mlrLangInUse'].slice(0, 2).toLowerCase()).compare);
                    }
                    //console.log('groups_channels after sort=', groups_channels);
                    for (j in groups_channels) {
                        for (i in groups_channels[j]) {
                            groups_channels[j][i] = JSON.parse(groups_channels[j][i]);
                            groups_channels[j][i].title = groups_channels[j][i].title.slice(0, -3);
                        }
                    };
                    //console.log('groups_channels after sort json=', groups_channels);
                    for (i in groups) {
                        if (groups_channels[i].length != 0) {
                            div__ = document.createElement('div');
                            $(div__).prop('id', 'tabs-' + i).attr('id', 'tabs-' + i).addClass('slide'); //.addClass('hide-me');
                            for (j in groups_channels[i]) {
                                if (!groups_channels[i][j].pic.includes('file:///storage/emulated/0/Download/RAMF/Icons/')) {
                                    groups_channels[i][j].pic = 'images/empty.png';
                                }
                                else {
                                    groups_channels[i][j].pic = groups_channels[i][j].pic.replace('file:///storage/emulated/0/Download/RAMF/Icons', 'images');
                                }
                                $(div__).append('<div class="channel-line clearfix" channel-url="' + groups_channels[i][j].url + '"><img class="playlist_icon ' + localStorage['icons'] + '" src="' + groups_channels[i][j].pic + '"><div class="channel-name ' + localStorage['icons'] + '">' + groups_channels[i][j].title + '</div><div class="channel-is-scrambled ' + localStorage['icons'] + '">' + groups_channels[i][j].scramled + '</div></div>');
                            }
                            $(div_).append(div__);
                        }
                    }
                    $(div).append(div_);
                    $(div1).append(div);
                    $('#playlist-wrapper').append(div1);
                    if (show_arr.length <= +localStorage["last_category"]) localStorage["last_category"] = 0;
                    $('#headers').prop('selectedIndex', +localStorage["last_category"]);
                    ind = +localStorage["last_category"];
                    slideIndex = ind;
                    touch_slider();
                    move = +slides[0].offsetWidth * ind;
                    console.log("width=", slides[0].offsetWidth, "step=", ind, "move=", move);
                    sliderTrack.style.transition = 'transform 0s';
                    sliderTrack.style.transform = 'translate3d(-' + move + 'px, 0px, 0px)';
                    $('#headers').on('change', function (event) {
                        move = +slides[0].offsetWidth * (+$(this).val())
                        console.log("width=", slides[0].offsetWidth, "step=", +$(this).val(), "move=", move);
                        localStorage['last_category'] = $(this).val();
                        slideIndex = $(this).val();
                        sliderTrack.style.transition = 'transform 0s';
                        sliderTrack.style.transform = 'translate3d(-' + move + 'px, 0px, 0px)';
                    });
                    $('#slides').on('transitionend', function (event) {
                        //console.log(slideIndex);
                        localStorage["last_category"] = slideIndex;
                        $('#headers').prop('selectedIndex', +localStorage["last_category"]);
                    });
                }
                else {
                    //---------слайдер------------------------------------------
                    //console.log(show_arr);
                    //console.log(show_arr.length, "show_arr = ", show_arr);
                    dv = document.createElement('div');
                    $(dv).addClass('slider-categories');
                    for (i in show_arr) {
                        if (groups_channels[i].length != 0) {
                            dv_1 = document.createElement('div');
                            a_ = document.createElement('input');
                            $(a_).addClass('none-visible').attr('type', 'radio').attr('name', 'slider-line').attr('id', 'cat-' + i);
                            b_ = document.createElement('label');
                            $(b_).attr('for', 'cat-' + i).text(groups[i]).addClass('slider-category');
                            $(dv_1).append(a_);
                            $(dv_1).append(b_);
                            $(dv).append(dv_1);
                        }
                    }
                    div = document.createElement('div');
                    $(div).prop('id', 'tabs').attr('id', 'tabs').addClass('slider-list');
                    div_s = document.createElement('div');
                    $(div_s).addClass('slider').append(div);
                    $('#playlist-wrapper').append(dv).append(div_s);
                    div_s = document.createElement('div');
                    $(div_s).prop('id', 'tabs').attr('id', 'tabs').addClass('slider-track');
                    //console.log('groups_channels before push=', groups_channels);
                    for (j in groups_channels) {
                        for (i in groups_channels[j]) {
                            if (groups_channels[j][i].title.slice(0, 1) == "*") {
                                groups_channels[j][i].title = groups_channels[j][i].title.slice(1);
                                groups_channels[j][i].scramled = "$";
                            }
                            else {
                                groups_channels[j][i].scramled = "";;
                            }
                            groups_channels[j][i].title += "   ";
                            groups_channels[j][i] = JSON.stringify(groups_channels[j][i]);
                        }
                    };
                    //console.log('groups_channels before sort=', groups_channels);
                    //console.log(localStorage['mlrLangInUse'].slice(0, 2).toLowerCase());
                    for (j in groups_channels) {
                        //groups_channels[j].sort();
                        groups_channels[j].sort(new Intl.Collator(localStorage['mlrLangInUse'].slice(0, 2).toLowerCase()).compare);
                    }
                    //console.log('groups_channels after sort=', groups_channels);
                    for (j in groups_channels) {
                        for (i in groups_channels[j]) {
                            groups_channels[j][i] = JSON.parse(groups_channels[j][i]);
                            groups_channels[j][i].title = groups_channels[j][i].title.slice(0, -3);
                        }
                    };
                    //console.log('groups_channels after sort json=', groups_channels);
                    for (i in groups_channels) {
                        if (groups_channels[i].length != 0) {
                            div_ = document.createElement('div');
                            $(div_).prop('id', 'tabs-' + i).attr('id', 'tabs-' + i).addClass('slide');
                            for (j in groups_channels[i]) {
                                if (!groups_channels[i][j].pic.includes('file:///storage/emulated/0/Download/RAMF/Icons/')) {
                                    groups_channels[i][j].pic = 'images/empty.png';
                                }
                                else {
                                    groups_channels[i][j].pic = groups_channels[i][j].pic.replace('file:///storage/emulated/0/Download/RAMF/Icons', 'images');
                                }
                                $(div_).append('<div class="channel-line clearfix" channel-url="' + groups_channels[i][j].url + '"><img class="playlist_icon ' + localStorage['icons'] + '" src="' + groups_channels[i][j].pic + '"><div class="channel-name ' + localStorage['icons'] + '">' + groups_channels[i][j].title + '</div><div class="channel-is-scrambled ' + localStorage['icons'] + '">' + groups_channels[i][j].scramled + '</div></div>');
                            }
                            $(div_s).append(div_);
                        }
                    }
                    $('#tabs').append(div_s);
                    if (show_arr.length <= +localStorage["last_category"]) localStorage["last_category"] = 0;
                    document.getElementsByClassName('none-visible')[localStorage["last_category"]].checked = true;
                    document.getElementsByClassName('slider-category')[localStorage["last_category"]].scrollIntoView({
                        block: "center",
                        inline: "center",
                        behavior: "smooth"
                    });
                    ind = +localStorage["last_category"];
                    slideIndex = ind;
                    touch_slider();
                    move = +slides[0].offsetWidth * ind;
                    console.log("width=", slides[0].offsetWidth, "step=", ind, "move=", move);
                    sliderTrack.style.transition = 'transform 0s';
                    sliderTrack.style.transform = 'translate3d(-' + move + 'px, 0px, 0px)';
                    $('.none-visible').on('change', function (event) {
                        console.log('offsetLeft=', $(this).prop('offsetLeft'), 'id=', $(this).attr("id"));
                        ind = $('.none-visible').index(this);
                        slideIndex = $('.none-visible').index(this);
                        move = +slides[0].offsetWidth * ind;
                        console.log("width=", slides[0].offsetWidth, "step=", ind, "move=", move);
                        localStorage['last_category'] = ind;
                        sliderTrack.style.transition = 'transform 0s';
                        sliderTrack.style.transform = 'translate3d(-' + move + 'px, 0px, 0px)';
                    });
                    $('#tabs').on('transitionend', function (event) {
                        //console.log(slideIndex);
                        localStorage["last_category"] = slideIndex;
                        document.getElementsByClassName('none-visible')[localStorage["last_category"]].checked = true;
                        document.getElementsByClassName('slider-category')[localStorage["last_category"]].scrollIntoView({
                            block: "center",
                            inline: "center",
                            behavior: "smooth"
                        });
                    });
                };
                //---save(download) playlist and call iptv player----------
            }
            $('.play-button').on('click touch', function (event) {
                var pl_list = "file:///storage/emulated/0/Download/RAMF/Playlists/" + filename;
                //   console.log(pl_list);
                //==========================================================
                //var ref = cordova.InAppBrowser.open(pl_list, '_blank', 'location=yes');
                //=========================================================
                var successCallback = function (data) {
                    console.log("Success!" + JSON.stringify(data));
                };
                var errorCallback = function (errMsg) {
                    console.log("Error! " + errMsg);
                };
                //-------------------------------------------
                /*
                window.plugins.launcher.canLaunch({
                    packageName: 'ru.iptvremote.android.iptv', //'com.hustmobile.goodplayer' //'ru.iptvremote.android.iptv'//'com.bsplayer.bspandroid.free'
                }, successCallback, errorCallback);
                //---------------------------------------------
                window.plugins.launcher.canLaunch({
                    uri: pl_list,
                    dataType: 'application/x-mpegURL'
                }, successCallback, errorCallback);
                //---------------------------------------------
                window.plugins.launcher.canLaunch({
                    uri: pl_list,
                    dataType: 'application/x-mpegURL', //'application/vnd.apple.mpegURL',//'video/mp2t', // //'video/*',//'text/plain', //
                    getAppList: true
                }, successCallback, errorCallback);
                //-- -- -- -- -- -- -- -
                window.plugins.launcher.launch({
                    packageName: 'ru.iptvremote.android.iptv', //'com.hustmobile.goodplayer', //'
                    uri: pl_list,
                    dataType: 'application/x-mpegURL' //'application/vnd.apple.mpegURL' //'video/mp2t' //'video/*' //
                }, successCallback, errorCallback);
                */
                //==========================================================
                if ($('.play-button').hasClass('player')) {
                    //cordova.plugins.fileOpener2.showOpenWithDialog
                    cordova.plugins.fileOpener2.open(pl_list, 'application/x-mpegURL', {
                        error: function (e) {
                            console.log('Error status: ' + e.status + ' - Error message: ' + e.message);
                        },
                        success: function () {
                            console.log('file opened successfully');
                        }
                    });
                }
                else {
                    $('.play-button').attr('disabled', 'disabled');
                    console.log("downloading player app...");
                    downloader.init({
                        folder: "Temporary"
                    });
                    //-----------------------------------------
                    console.log("device=", info);
                    //----------------------------------------
                    switch (info.architecture) {
                    case ("x86_64"):
                        sw = "https://ntt-technologies.com/doc/IPTV_v.6.1.11(4103)(4.2-10.0)(x86-64).apk";
                        break;
                    case ("x86"):
                        sw = "https://ntt-technologies.com/doc/IPTV_v.6.1.11(2103)(4.2-10.0)(x86).apk";
                        break;
                    case ("arm64-v8a"):
                        sw = "https://ntt-technologies.com/doc/IPTV_v.6.1.11(3103)(4.2-10.0)(arm64-8a).apk";
                        break;
                    case ("armeabi-v7a"):
                        sw = "https://ntt-technologies.com/doc/IPTV_v.6.1.11(1103)(4.2-10.0)(arm7a).apk";
                        break;
                    default:
                        sw = "";
                    }
                    if (sw != "") {
                        downloader.get(sw, null, "IPTV.apk");
                        document.addEventListener('DOWNLOADER_downloadProgress', function (event) {
                            var data = event.data;
                            //console.log(data[0]);
                            $('.play-button').text(resolveMLStringId('start_page_34') + data[0] + '%');
                            if (data[0] == 100) {
                                document.addEventListener('DOWNLOADER_downloadSuccess', function (event) {
                                    var data = event.data;
                                    console.log(data);
                                    console.log(data[0]);
                                    console.log(data[0].name, data[0].nativeURL);
                                    cordova.plugins.fileOpener2.open(data[0].nativeURL, 'application/vnd.android.package-archive', {
                                        error: function (e) {
                                            console.log('Error status: ' + e.status + ' - Error message: ' + e.message);
                                        },
                                        success: function () {
                                            console.log('file opened successfully');
                                        }
                                    });
                                    /*apkInstaller.install(data[0].name, function (msg) {
                                        // Start the installer
                                        console.log('Start the installer: ', msg);
                                    }, function (error) {
                                        console.log('Install Error !!: ' + error);
                                        $('.play-button').removeClass('disabled').text(resolveMLStringId('start_page_33'));
                                    });*/
                                    /*window.plugins.launcher.launch({
                                        packageName: 'vnd.android.package-archive',
                                        uri: data[0].nativeURL,
                                    }, successCallback, errorCallback);*/
                                });
                            }
                        });
                    }
                    else {
                        $('.play-button').text(resolveMLStringId('start_page_35'));
                    }
                }
                //---------------------------------
                /*
                window.plugins.launcher.launch({
                    packageName: 'com.android.vending',
                    uri: 'https://play.google.com/store/apps/details?id=ru.iptvremote.android.iptv.pro',
                }, successCallback, errorCallback);
                */
                //------------------------------
                /*
                var fileTransfer = new FileTransfer();
                // Get cordova file data directory (app sandbox directory)
                // file:///data/user/0/io.cordova.apk.installer.sample/files/
                var sandBoxDirectory = cordova.file.dataDirectory;
                // Please set apk download path
                var apkUrl = 'https://download.apkpure.com/b/APK/cnUuaXB0dnJlbW90ZS5hbmRyb2lkLmlwdHZfMzEwM19jY2M2ZWU3Mw?_fn=SVBUVl92Ni4xLjExX2Fwa3B1cmUuY29tLmFwaw&as=33ff9fbffe335018120fa234db7edabd61fc3fc1&ai=2139913010&at=1643921225&_sa=ai%2Cat&k=0ddeb6ae21e629c7bd739c691bf3d8dd61fee249&r=https%3A%2F%2Fm.apkpure.com%2Fiptv%2Fru.iptvremote.android.iptv&_p=cnUuaXB0dnJlbW90ZS5hbmRyb2lkLmlwdHY&c=1%7CVIDEO_PLAYERS%7CZGV2PUFsZXhhbmRlciUyMFNvZnJvbm92JnQ9YXBrJnM9MjMzNjM2MjMmdm49Ni4xLjExJnZjPTMxMDM';
                // Get file name by apk url;
                var fileName = 'file.apk'; //apkUrl.match(/[^/]+$/i)[0];
                fileTransfer.download(apkUrl, sandBoxDirectory + fileName, function (entry) {
                    console.log("Successful download...");
                    console.log("download complete: " + entry.toURL());
                    // Install app
                    apkInstaller.install(fileName, function (msg) {
                        // Start the installer
                        console.log(msg);
                    }, function (error) {
                        console.log('Install Error !!: ' + error);
                    });
                }, function (error) {
                    console.log("download error source " + error.source);
                    console.log("download error target " + error.target);
                    console.log("upload error code" + error.code);
                }, false, {});
                /*
                console.log('installed.');
                //cordova.plugins.fileOpener2.showOpenWithDialog
                cordova.plugins.fileOpener2.open(pl_list, 'application/x-mpegURL', {
                    error: function (e) {
                        console.log('Error status: ' + e.status + ' - Error message: ' + e.message);
                    },
                    success: function () {
                        console.log('file opened successfully');
                    }
                });
                */
                //-------------------------------------------------------
                /*
                var onSuccess = function (data) {
                    console.log('message: ' + data.message);
                };

                function onError(error) {
                    console.log('message: ' + error.message);
                }
                window.cordova.plugins.FileOpener.openFile(pl_list, onSuccess, onError);
                */
                //---------------
                //fileOpener.open(pl_list);
                /*
                //=============================================================
                var sApp1 = startApp.set({
                    //   "action": "ACTION_MAIN",
                    "type": "application/x-mpegURL",
                    "package": 'ru.iptvremote.android.iptv', //"com.lampa.startapp",
                    //  "application": "ru.iptvremote.android.iptv",
                    "uri": pl_list,
                    "component": ["ru.iptvremote.android.iptv", "ru.iptvremote.android.iptv.ChannelsActivity"],
                    "intentstart": "startActivity",
                }).start();;
                */
                //       sApp1.check(function (values) { // success
                //          console.log(values);
                //      }, function (error) { // fail
                //          console.log(error);
                //       });
                //         sApp1.start();
                //     var sApp2 = startApp.extraFields(function (fields) { // success
                //        console.log(fields);
                //     }, function () { // fail
                //         console.log("fail");
                //     });
                event.preventDefault();
                return false;
            });
            //---------------------------------------------------------------
            $('select').on('change', function () {
                remove_disabled();
            });
            burger_menu_open_work(false);
            //==================playlist file writer=========================
            function write_file(playlist) {
                if (lines.length > 0) {
                    //-------------------------------------------------------
                    console.log('File plugin');
                    dataObj = new Blob([lines.join("\r\n")], {
                        type: 'text/plain'
                    });
                    path = "file:///storage/emulated/0/Download/RAMF/Icons/";
                    //console.log(playlist);
                    filename = playlist;
                    if (filename.indexOf(".", 0) == 0) filename = filename.slice(1);
                    filename = filename.replace('_', '-');
                    console.log(filename);
                    //-----------------------------------------------
                    function copyIcons(folder) {
                        window.resolveLocalFileSystemURL(cordova.file.applicationDirectory + "www/images/" + folder, function (dirEntry) {
                            console.log('icons COPY FROM file system open: ' + dirEntry.name, dirEntry.nativeURL);
                            //createFile(dirEntry, filename, false);
                            //createDirectory(dirEntry);
                            copyDir(dirEntry);
                            //-----------------------------------------------
                            function successD(entry) {
                                console.log("Exported icons folder path: " + entry.fullPath);
                            }

                            function failD(e) {
                                sound = "images/kick.wav";
                                beep();
                                console.log("icons folder Copy-Past failed: ");
                                console.log(JSON.stringify(e));
                            }

                            function copyDir(entry) {
                                window.resolveLocalFileSystemURL(path, function (dirEntry) {
                                    console.log('icons PASTE TO file system open: ' + dirEntry.name, dirEntry.nativeURL);
                                    entry.copyTo(dirEntry, null, successD, failD);
                                }, function (e) {
                                    sound = "images/kick.wav";
                                    beep();
                                    console.log("Failed filesystem load: ", dirEntry.name);
                                    console.log(JSON.stringify(e));
                                });
                            }
                            //----------------------------------------------
                            /*
                                1: 'NOT_FOUND_ERR',
                                2: 'SECURITY_ERR',
                                3: 'ABORT_ERR',
                                4: 'NOT_READABLE_ERR',
                                5: 'ENCODING_ERR',
                                6: 'NO_MODIFICATION_ALLOWED_ERR',
                                7: 'INVALID_STATE_ERR',
                                8: 'SYNTAX_ERR',
                                9: 'INVALID_MODIFICATION_ERR',
                                10: 'QUOTA_EXCEEDED_ERR',
                                11: 'TYPE_MISMATCH_ERR',
                                12: 'PATH_EXISTS_ERR'
                            */
                            //-----------------------------------------------
                        }, function (e) {
                            sound = "images/kick.wav";
                            beep();
                            console.log("Failed filesystem load: ");
                            console.log(JSON.stringify(e));
                        });
                    }
                    //-----------------------------------------------
                    function createFile(subdirEntry, fileName, isAppend) {
                        // Creates a new file or returns the file if it already exists.
                        subdirEntry.getFile(fileName, {
                            create: true,
                            exclusive: false
                        }, function (fileEntry) {
                            console.log("create file: " + fileEntry.fullPath);
                            writeFile(fileEntry, dataObj, isAppend);
                        }, function (e) {
                            sound = "images/kick.wav";
                            beep();
                            console.log("Failed file create: ")
                            console.log(JSON.stringify(e));
                        });
                    }
                    //------------------------------------------------
                    function writeFile(fileEntry, dataObj) {
                        // Create a FileWriter object for our FileEntry
                        fileEntry.createWriter(function (fileWriter) {
                            fileWriter.onwriteend = function () {
                                console.log("Successful file write...");
                                sound = "images/puck.wav";
                                beep();
                                //    readFile(fileEntry);
                            };
                            fileWriter.onerror = function (e) {
                                sound = "images/kick.wav";
                                beep();
                                console.log("Failed file write: " + e.toString());
                            };
                            fileWriter.write(dataObj);
                        });
                    }
                    //--------------------------------------------------
                    function createDirectoryRAMF(dirEntry) {
                        dirEntry.getDirectory('RAMF', {
                            create: true,
                            exclusive: false
                        }, function (dEntry) {
                            console.log('RAMF folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                            //=======export 1======================================
                            dEntry.getDirectory('Playlists', {
                                create: true,
                                exclusive: false
                            }, function (subDirEntry) {
                                createFile(subDirEntry, filename, false);
                            }, function (e) {
                                sound = "images/kick.wav";
                                beep();
                                console.log("Failed filesystem load: ", "Playlists");
                                console.log(JSON.stringify(e));
                            });
                            //=======export 2======================================
                            dEntry.getDirectory('Reports', {
                                create: true,
                                exclusive: false
                            }, function (subDirEntry) {}, function (e) {
                                sound = "images/kick.wav";
                                beep();
                                console.log("Failed filesystem load: ", "Reports");
                                console.log(JSON.stringify(e));
                            });
                            //=======export 3======================================
                            dEntry.getDirectory('Icons', {
                                create: true,
                                exclusive: false
                            }, function (subDirEntry) {
                                //createFile(subDirEntry, filename);
                                //-----------------------------------------
                                folder1 = "Telekarta_icons";
                                window.resolveLocalFileSystemURL(path + folder1, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log(folder1 + " folder will be created: ");
                                            copyIcons(folder1);
                                        }
                                    })
                                    //-----------------------------------------
                                folder2 = "NTV_plus_icons";
                                window.resolveLocalFileSystemURL(path + folder2, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log(folder2 + " folder will be created: ");
                                            copyIcons(folder2);
                                        }
                                    })
                                    //-----------------------------------------
                                folder3 = "Arab_icons";
                                window.resolveLocalFileSystemURL(path + folder3, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log(folder3 + " folder will be created: ");
                                            copyIcons(folder3);
                                        }
                                    })
                                    //-----------------------------------------
                                folder4 = "Minsk-Moscow_ter_icons";
                                window.resolveLocalFileSystemURL(path + folder4, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log(folder4 + " folder will be created: ");
                                            copyIcons(folder4);
                                        }
                                    })
                                    //-------------------------------------------
                                folder5 = "55E_icons";
                                window.resolveLocalFileSystemURL(path + folder5, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log(folder5 + " folder will be created: ");
                                            copyIcons(folder5);
                                        }
                                    })
                                    //-------------------------------------------
                                folder6 = "MTIS_icons";
                                window.resolveLocalFileSystemURL(path + folder6, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log(folder6 + " folder will be created: ");
                                            copyIcons(folder6);
                                        }
                                    }) //-------------------------------------------
                                folder7 = "Big_Bang_TV_icons";
                                window.resolveLocalFileSystemURL(path + folder7, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log(folder7 + " folder will be created: ");
                                            copyIcons(folder7);
                                        }
                                    })
                                    //-------------------------------------------
                            }, function (e) {
                                sound = "images/kick.wav";
                                beep();
                                console.log("Failed filesystem load: ", "Icons");
                                console.log(JSON.stringify(e));
                            });
                            //=======export 4======================================
                            dEntry.getDirectory('Configs', {
                                create: true,
                                exclusive: false
                            }, function (subDirEntry) {
                                //createFile(subDirEntry, filename);
                                /*folder4 = "file:///storage/emulated/0/Configs/App_confings";
                                    window.resolveLocalFileSystemURL(folder4, function (dirEntry) {
                                        console.log('Icons folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                    }, function (e) {
                                        console.log(JSON.stringify(e));
                                        if (e.code == 1) {
                                            console.log("Icons folder will be created: ");
                                            //   copyIcons(folder4);
                                        }
                                    })*/
                            }, function (e) {
                                sound = "images/kick.wav";
                                beep();
                                console.log("Failed filesystem load: ", "Configs");
                                console.log(JSON.stringify(e));
                            });
                            //=======export 5======================================
                            dEntry.getFile('.nomedia', {
                                create: true,
                                exclusive: false
                            }, function (fileEntry) {
                                console.log("create file: " + fileEntry.fullPath);
                                //writeFile(fileEntry, dataObj, isAppend);
                            }, function (e) {
                                sound = "images/kick.wav";
                                beep();
                                console.log("Failed file create: ")
                                console.log(JSON.stringify(e));
                            });
                            //----------------------------------------------------
                        }, function (e) {
                            sound = "images/kick.wav";
                            beep();
                            console.log("Failed filesystem load: ", "RAMF");
                            console.log(JSON.stringify(e));
                        });
                    }
                    //-----------------------------------------
                    window.resolveLocalFileSystemURL("file:///storage/emulated/0/Download/", function (dirEntry) {
                        console.log('file system open: ' + dirEntry.name, dirEntry.nativeURL);
                        //createFile(dirEntry, filename, false);
                        createDirectoryRAMF(dirEntry);
                    }, function (e) {
                        sound = "images/kick.wav";
                        beep();
                        console.log("Failed filesystem load: ", "file:///storage/emulated/0/Download/");
                        console.log(JSON.stringify(e));
                    });
                    //-------------------------------------------------------------
                    /*
                    window.requestFileSystem(window.TEMPORARY, 5 * 1024 * 1024, function (fs) {
                        console.log('file system open: ' + JSON.stringify(fs.root) + '---' + fs.name);
                        resolveLocalFileSystemURL(fs.name, function (entry) {
                            var nativePath = entry.toURL();
                            console.log('Native URI: ' + nativePath);
                        });
                        createFile(fs.root, filename, false);
                    }, function (e) {
                        sound = "images/kick.wav";
                        beep();
                        console.log("Failed filesystem load: ");
                        console.log(JSON.stringify(e));
                    });
                    */
                    //---------------------------------------------------------
                }
            }
            //===================backgound detector==========================
            var isAppInForeground = true;
            document.addEventListener("pause", function pauseCallback() {
                isAppInForeground = false;
                console.log("pause");
                clearInterval(fps_monitor);
                stop_event();
            }, false);
            document.addEventListener("resume", function resumeCallback() {
                isAppInForeground = true;
                console.log("resume");
                //start_event_list();
                go_to_connect_page();
            }, false);
        });
    })(jQuery);
}
//---------------- touch slider  -------------------------------
var slider, slides, sliderTrack, sliderList, slideIndex;

function touch_slider() {
    slider = document.querySelector('.slider');
    slides = slider.querySelectorAll('.slide');
    sliderList = slider.querySelector('.slider-list');
    sliderTrack = slider.querySelector('.slider-track');
    let slideWidth = slides[0].offsetWidth,
        /*  arrows = slider.querySelector('.slider-arrows'),
      prev = arrows.children[0],
      next = arrows.children[1],*/
        posInit = 0,
        posX1 = 0,
        posX2 = 0,
        posY1 = 0,
        posY2 = 0,
        posFinal = 0,
        isSwipe = false,
        isScroll = false,
        allowSwipe = true,
        transition = true,
        nextTrf = 0,
        prevTrf = 0,
        lastTrf = --slides.length * slideWidth,
        posThreshold = slides[0].offsetWidth * 0.05, //0.1,/*0.35,*/
        trfRegExp = /([-0-9.]+(?=px))/,
        swipeStartTime,
        swipeEndTime,
        getEvent = function () {
            return (event.type.search('touch') !== -1) ? event.touches[0] : event;
        },
        slide = function () {
            if (transition) {
                sliderTrack.style.transition = 'transform .3s'; //'transform .5s';
            }
            sliderTrack.style.transform = `translate3d(-${slideIndex * slideWidth}px, 0px, 0px)`;
            //  prev.classList.toggle('disabled', slideIndex === 0);
            //  next.classList.toggle('disabled', slideIndex === --slides.length);
        },
        swipeStart = function () {
            let evt = getEvent();
            if (allowSwipe) {
                swipeStartTime = Date.now();
                transition = true;
                nextTrf = (slideIndex + 1) * -slideWidth;
                prevTrf = (slideIndex - 1) * -slideWidth;
                posInit = posX1 = evt.clientX;
                posY1 = evt.clientY;
                sliderTrack.style.transition = '';
                document.addEventListener('touchmove', swipeAction);
                document.addEventListener('mousemove', swipeAction);
                document.addEventListener('touchend', swipeEnd);
                document.addEventListener('mouseup', swipeEnd);
                sliderList.classList.remove('grab');
                sliderList.classList.add('grabbing');
            }
        },
        swipeAction = function () {
            let evt = getEvent(),
                style = sliderTrack.style.transform,
                transform = +style.match(trfRegExp)[0];
            posX2 = posX1 - evt.clientX;
            posX1 = evt.clientX;
            posY2 = posY1 - evt.clientY;
            posY1 = evt.clientY;
            if (!isSwipe && !isScroll) {
                let posY = Math.abs(posY2);
                if (Math.abs(posX2) < posY) {
                    isScroll = true;
                    allowSwipe = false;
                }
                else if (Math.abs(posX2) > posY) {
                    isSwipe = true;
                }
            }
            if (isSwipe) {
                if (slideIndex === 0) {
                    if (posInit < posX1) {
                        setTransform(transform, 0);
                        return;
                    }
                    else {
                        allowSwipe = true;
                    }
                }
                // запрет ухода вправо на последнем слайде
                if (slideIndex === --slides.length) {
                    if (posInit > posX1) {
                        setTransform(transform, lastTrf);
                        return;
                    }
                    else {
                        allowSwipe = true;
                    }
                }
                if (posInit > posX1 && transform < nextTrf || posInit < posX1 && transform > prevTrf) {
                    reachEdge();
                    return;
                }
                sliderTrack.style.transform = `translate3d(${transform - posX2}px, 0px, 0px)`;
            }
        },
        swipeEnd = function () {
            posFinal = posInit - posX1;
            isScroll = false;
            isSwipe = false;
            document.removeEventListener('touchmove', swipeAction);
            document.removeEventListener('mousemove', swipeAction);
            document.removeEventListener('touchend', swipeEnd);
            document.removeEventListener('mouseup', swipeEnd);
            sliderList.classList.add('grab');
            sliderList.classList.remove('grabbing');
            if (allowSwipe) {
                swipeEndTime = Date.now();
                if (Math.abs(posFinal) > posThreshold || swipeEndTime - swipeStartTime < 100) {
                    if (posInit < posX1) {
                        slideIndex--;
                    }
                    else if (posInit > posX1) {
                        slideIndex++;
                    }
                }
                if (posInit !== posX1) {
                    allowSwipe = false;
                    slide();
                }
                else {
                    allowSwipe = true;
                }
            }
            else {
                allowSwipe = true;
            }
        },
        setTransform = function (transform, comapreTransform) {
            if (transform >= comapreTransform) {
                if (transform > comapreTransform) {
                    sliderTrack.style.transform = `translate3d(${comapreTransform}px, 0px, 0px)`;
                }
            }
            allowSwipe = false;
        },
        reachEdge = function () {
            transition = false;
            swipeEnd();
            allowSwipe = true;
        };
    sliderTrack.style.transform = 'translate3d(0px, 0px, 0px)';
    sliderList.classList.add('grab');
    sliderTrack.addEventListener('transitionend', () => allowSwipe = true);
    slider.addEventListener('touchstart', swipeStart);
    slider.addEventListener('mousedown', swipeStart);
    /* arrows.addEventListener('click', function () {
         let target = event.target;
         if (target.classList.contains('next')) {
             slideIndex++;
         }
         else if (target.classList.contains('prev')) {
             slideIndex--;
         }
         else {
             return;
         }
         slide();
     }); */
}
//--------------------------------------------------------------
//---------------------------------------------------
document.addEventListener('deviceready', onDeviceReady, false);
