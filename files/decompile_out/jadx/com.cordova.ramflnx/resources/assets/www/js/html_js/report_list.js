//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
}
document.addEventListener('deviceready', onDeviceReady, false);
//------------------------------------------------------------------------
var dd = '';
(function ($) {
    $(function () {
        const bad_int_val = -2;
        const good_int_val = -1;
        const fine_int_val = 0;
        const no_val_1 = '-';
        const no_val_1_1 = '-.-';
        const no_val_1_2 = '-.-';
        const no_val_2 = '-';
        const no_val_2_1 = '-.-';
        const no_val_2_2 = '-.-';
        var channels, fr;
        var report_name = '';
        $('.share-button').on('click', function (event) {
            var js_text = '';
            var css_text = '';
            var css_text2 = '';
            $.ajax({
                url: 'js/html_js/report_list_download.js',
                type: 'get',
                complete: function (jqXHR) {
                    js_text = jqXHR.responseText;
                    $.ajax({
                        url: 'css/style.css',
                        type: 'get',
                        complete: function (jqXHR) {
                            css_text = jqXHR.responseText;
                            $.ajax({
                                url: 'css/report_list.css',
                                type: 'get',
                                complete: function (jqXHR) {
                                    css_text2 = jqXHR.responseText;
                                    text = '<html><head>' + '<meta http-equiv="Content-Type" content="text/html; charset=utf-8">\n' + '<meta name="viewport" content="width=device-width, initial-scale=1.0">' + '<style>' + css_text + '</style>' + '<style>' + css_text2 + '</style>' + '</head><body>';
                                    text += '<div class="report-name">' + report_name + '</div>';
                                    text += $('#report_wrapper')[0].outerHTML;
                                    text += '<script type="text/javascript">' + dd + js_text + '</script></body></html>';
                                    //-------------------------------------------------------
                                    console.log('File plugin');
                                    dataObj = new Blob([text], {
                                        type: 'text/html' //text'plain
                                    });
                                    var path = "file:///storage/emulated/0/Download/RAMF/Reports";
                                    var filename = report_name + '.html';
                                    console.log(path + "/" + filename);
                                    //-----------------------------------------------
                                    function writeFile(fileEntry, dataObj) {
                                        // Create a FileWriter object for our FileEntry
                                        fileEntry.createWriter(function (fileWriter) {
                                            fileWriter.onwriteend = function () {
                                                console.log("Successful file write...");
                                                sound = "images/puck.wav";
                                                beep();
                                                //    readFile(fileEntry);
                                                console.log($('.share').text());
                                                window.plugins.socialsharing.share(($('.share').text()), null, (path + "/" + filename));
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
                                    function createFile(dirEntry, fileName, isAppend) {
                                        // Creates a new file or returns the file if it already exists.
                                        dirEntry.getFile(fileName, {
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
                                    //--------------------------------------------------
                                    function createDirectoryRAMF(dirEntry) {
                                        dirEntry.getDirectory('RAMF', {
                                            create: true,
                                            exclusive: false
                                        }, function (dEntry) {
                                            console.log('RAMF folder already present: ' + dirEntry.name, dirEntry.nativeURL);
                                            //=======export ======================================
                                            dEntry.getDirectory('Reports', {
                                                create: true,
                                                exclusive: false
                                            }, function (subDirEntry) {
                                                createFile(subDirEntry, filename, false);
                                            }, function (e) {
                                                sound = "images/kick.wav";
                                                beep();
                                                console.log("Failed filesystem load: ", "Reports");
                                                console.log(JSON.stringify(e));
                                            }); //-------------------------------------------
                                        }, function (e) {
                                            sound = "images/kick.wav";
                                            beep();
                                            console.log("Failed filesystem load: ", "RAMF");
                                            console.log(JSON.stringify(e));
                                        });
                                    }
                                    //-----------------------------------------
                                    window.resolveLocalFileSystemURL("file:///storage/emulated/0/Download", function (dirEntry) {
                                        console.log('file system open: ' + dirEntry.name, dirEntry.nativeURL);
                                        //createFile(dirEntry, filename, false);
                                        createDirectoryRAMF(dirEntry);
                                    }, function (e) {
                                        sound = "images/kick.wav";
                                        beep();
                                        console.log("Failed filesystem load: ", "file:///storage/emulated/0/Download");
                                        console.log(JSON.stringify(e));
                                    });
                                }
                            });
                        }
                    });
                }
            });
        });

        function new_report_name(name) {
            name_ = name;
            if (name.indexOf('stb_ethalon_rpt_') == 0) {
                name_ = name.replace('stb_ethalon_rpt_', 'Ref.room');
                name_ = name_.slice(0, -4);
            }
            if (name.indexOf('dish_ethalon_rpt_') == 0) {
                name_ = name.replace('dish_ethalon_rpt_', 'Ref.dish');
                name_ = name_.slice(0, -4);
            }
            if (name.indexOf('rpt_') == 0) {
                name_ = name.replace('rpt_', 'Regular');
                if (name_.includes('E_') == true) name_ = name_.replace('E_', 'E.');
                if (name_.includes('W_') == true) name_ = name_.replace('W_', 'W.');
                name_ = name_.replace('-', '.');
                name_ = name_.replace('-', '.');
                name_ = name_.split('_');
                //console.log(name_);
                if (name_[1].includes('E.') == true) {
                    name_[1] = name_[1].split('E.');
                    //console.log(name_[1]);
                    name_[1][0] = (name_[1][0] / 10).toFixed(1);
                    //console.log(name_[1]);
                    name_[1] = name_[1].join('E.');
                    //console.log(name_[1]);
                }
                if (name_[1].includes('W.') == true) {
                    name_[1] = name_[1].split('W.');
                    name_[1][0] = (name_[1][0] / 10).toFixed(1);
                    name_[1] = name_[1].join('W.');
                }
                name_[2] = name_[2] + '-' + name_[3];
                name_ = name_.slice(0, -2);
                name_ = name_.join('_');
                if (name_.includes('0.0W') == true) name_ = name_.replace('0.0W', 'TER');
                if (name_.includes('9.1E') == true) name_ = name_.replace('9.1E', 'CAB');
            }
            return name_;
        }
        window.new_report_name = new_report_name;

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                sendComandToResiver('channelList', 'get', {}, function (jqXHR) {
                    if (jqXHR.responseText != undefined) {
                        channels = JSON.parse(jqXHR.responseText);
                        if ($('#report_list').length > 0) {
                            sendAjaxToResiverCustomUrl(url_to_resiver() + 'mnt/flash/e/ls.json', 'get', {}, function (jqXHR) {
                                ls_json = JSON.parse(jqXHR.responseText);
                                // console.log(ls_json);
                                var a_ = [];
                                // console.log(ls_json.dir_list);
                                ls_json.dir_list.forEach(function (item, index) {
                                    a_.push(item.name.replace(/\.bin$/, '.json'));
                                });
                                a_.sort();
                                $('#report_list').children().remove();
                                $('#report_list').append('<option value="-1">' + resolveMLStringId('report_list_3') + '</option>');
                                //  console.log(a_);
                                a_.forEach(function (el, id) {
                                    report_path = ls_json.partition + ':/' + el;
                                    $('#report_list').append('<option value="' + report_path + '">' + new_report_name(el) + '</option>');
                                });
                            });
                        }
                    }
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;

        function set_report_name(new_name_to_download) {
            report_name = new_name_to_download;
        }
        window.set_report_name = set_report_name;
        if ($('#report_list').length > 0) {
            $('#report_list').on('change', function (event) {
                set_report_name($(this).find('option:selected').text());
                filePath = $(this).val();
                if (filePath != "-1") {
                    sendComandToResiver('returnReport&report_name=' + filePath, 'get', {}, function (jqXHR) {
                        if (jqXHR.responseText != undefined) {
                            report_json = JSON.parse(jqXHR.responseText);
                            // console.log(report_json);
                            createReportStructure(report_json);
                        }
                    });
                }
                else {
                    $('#report_wrapper').children().remove();
                    $('#button-wrapper').addClass('hide-on-load');
                }
                remove_disabled();
                return false;
            });
        }

        function createReportStructure(json_report) {
            $('#button-wrapper').addClass('hide-on-load');
            // console.log(json_report);
            //json_report = report;
            json_report.common_param.sort(function (a, b) {
                return a.freq - b.freq;
                // if(a.freq<b.freq)
                //   return -1;
                // if(a.freq>b.freq)
                //   return 1;
                // return 0;
            });
            window.json_data = json_report;
            $('#report_wrapper').children().remove();
            setTimeout(function () {
                $('#report_wrapper').append(default_information(json_report));
                if (+json_report.common_param[0].freq < 30000) { // sat mode tests only
                    fr = "TP";
                    psu_html(json_report);
                    lnb_v_html(json_report);
                    lnb_ma_html(json_report);
                    protocol_3d_html(json_report);
                    lnb_3d_html(json_report);
                    err_3d_html(json_report);
                    spectrum_html(json_report);
                    //    cross_polarization_html(json_report);
                    //    interference_html(json_report);
                }
                else {
                    fr = "MUX";
                }
                rssi_html(json_report);
                if (+json_report.common_param[0].freq < 30000) { // sat mode tests only
                    carrier_offset_html(json_report);
                }
                c_n_html(json_report);
                lm_html(json_report);
                transponders_html(json_report);
                pe_html(json_report);
                setTimeout(function () {
                    $('.divergence-span').each(function (id, el) {
                        // console.log($(el).parent().parent(), $(el).parent().parent().height());
                        // $(el).parent().parent().height($(el).parent().parent().height());
                        $(el).parent().next().prepend(el);
                        $(el).css('left', 'calc(' + $(el).next().css('left') + ' - 4.5rem)').css('position', 'absolute');
                    });
                    // $('.row-carrier-offset .average-span').parent().parent().height($('.row-carrier-offset .average-span').parent().parent().height());
                    $('.row-carrier-offset .average-span').parent().next().prepend($('.row-carrier-offset .average-span'));
                    $('.row-carrier-offset .average-span').css('left', 'calc(' + $('.row-carrier-offset .average-span').next().css('left') + ' - 4.5rem)').css('position', 'absolute');
                }, 100);
                $('#button-wrapper').removeClass('hide-on-load');
            }, 100);
        }
        window.createReportStructure = createReportStructure;
        //===============================================================================
        function default_information(json_data) {
            d = document.createElement('div');
            d = $(d);
            d.addClass('base-information');
            d.append('<div class="date-row"><span>Date:</span> <span>' + json_data.date + '</span></div>');
            d.append('<div><span>Longtitude:</span> <span>' + Math.abs(json_data.user.longtitude) + (json_data.user.longtitude > 0 ? 'E' : 'W') + '</span>, ' + '<span>Laltitude:</span> <span>' + Math.abs(json_data.user.altitude) + (json_data.user.altitude > 0 ? 'N' : 'S') + '</span></div>');
            if (+json_data.common_param[0].freq < 30000 && is_3d_detected(json_data)) { // sat mode only and 3d enabled
                if (json_data.dish.vendor == "" && json_data.dish.model == "") {
                    dish = dish = '<span> Unknown vendor/model </span>, <span>diameter:</span><span>' + json_data.dish.diameter + '</span>, <span>offset:</span><span>' + json_data.dish.offset + '</span>';
                }
                else {
                    dish = '<span>' + json_data.dish.vendor + '</span> <span>' + json_data.dish.model + '</span>, <span>diameter:</span><span>' + json_data.dish.diameter + '</span>, <span>offset:</span><span>' + json_data.dish.offset + '</span>';
                }
                d.append('<div><span>Dish:</span> ' + dish + '</div>');
            }
            d.append('<div><span>STB software:</span> ' + json_data.version.report.software + '</div>');
            d.append('<div><span>STB ID:</span> ' + json_data.version.report.serial + '</div>');
            if (+json_data.common_param[0].freq < 30000) { // sat mode only
                d.append('<div class="sat-row"><span>Satellite:</span> <span>' + json_data.sat_position + ' ' + json_data.sat_name + '</span>, <span>TP num:</span> <span>' + json_data.tp_num + '</span></div>');
                l1 = json_data.lnb_info.low_freq;
                l2 = json_data.lnb_info.high_freq;
                l3 = json_data.user.lnb_3d_serial;
                /* 3D: Off */
                d.append('<div><span>LNB LOF:</span> <span>' + l1 + '/' + l2 + '</span>, <span>3D</span>: <span>S/N</span>: <span>' + l3 + '</span></div>');
                l_1 = json_data.lnb_info['dsq1.0_port'] == 0 ? 'Off' : 'Port' + json_data.lnb_info['dsq1.0_port'];
                l_2 = json_data.lnb_info['dsq1.1_port'] == 0 ? 'Off' : 'Port' + json_data.lnb_info['dsq1.1_port'];
                l_3 = json_data.lnb_info['positioner_type'] == 0 ? 'Off' : (json_data.lnb_info['positioner_type'] == 1) ? 'DiSEqC1.2' : 'USALS';
                d.append('<div><span>DiSEqC:</span> <span>1.0:</span> <span>' + l_1 + '</span>, <span>1.1:</span> <span>' + l_2 + '</span>, <span>Motor:</span> <span>' + l_3 + '</span></div>');
            }
            else {
                if (+json_data.common_param[0].sr >= 100) { // cable mode
                    d.append('<div class="sat-row"><span>Cable</span>, <span>MUX num:</span> <span>' + json_data.tp_num + '</span></div>')
                }
                else { // ter mode
                    if (json_data.common_param[0].polarity == "H") {
                        l_4 = "OFF"
                    }
                    else {
                        l_4 = "5V"
                    }
                    d.append('<div class="sat-row"><span>Terrestrial</span>, <span>MUX num:</span> <span>' + json_data.tp_num + '</span></div>') /*<div><span>Antenna Power: ' + l_4 + '</span></div>')*/
                };
                //d.append('</div>');
            }
            return d;
        }

        function check_bad(value, bad1, bad2) {
            if (value < bad1) return true;
            if (bad2 != undefined && value > bad2) return true;
            return false;
        }

        function check_period(value, min, max) {
            if (min != undefined && max != undefined && value >= min && value < max) return true;
            return false;
        }

        function check_good(value, good1, good2, good3, good4) {
            if (check_period(value, good1, good2) || check_period(value, good3, good4)) return true;
            return false;
        }

        function check_fine(value, fine1, fine2) {
            if (fine2 != undefined) return check_period(value, fine1, fine2);
            return value >= fine1;
        }

        function get_text_status_by_int(array_of_int_status) {
            min = Math.min.apply(Math, array_of_int_status);
            if (min == bad_int_val) return 'bad';
            if (min == good_int_val) return 'good';
            if (min == fine_int_val) return 'fine';
            return '';
        }

        function check_values(callback_func, values) {
            a = [];
            i = 0;
            while (i < values.length) {
                a.push(callback_func(values[i]));
                i++;
            }
            return get_text_status_by_int(a);
        }

        function td_status_by_int(int_value) {
            return 'td-' + get_text_status_by_int([int_value]);
        }

        function title_status(status) {
            switch (status) {
            case 'green':
            case 'fine':
                status_text_img = 'g';
                wrapper_class = 'fine';
                break;
            case 'yellow':
            case 'good':
                status_text_img = 'y';
                wrapper_class = 'good';
                break;
            case 'red':
            case 'error':
            case 'bad':
                status_text_img = 'r';
                wrapper_class = 'bad';
                break;
            case 'spec':
                status_text_img = '';
                wrapper_class = 'spec';
                break;
            default:
                status_text_img = '';
                wrapper_class = '';
                break;
            }
            if (status_text_img != '')
            // status_text_img = '<img src="/images/dot-' + status_text_img + '.svg" class="status-image">';
                status_text_img = '';
            status_text = '<span class="status-image-wrapper ' + wrapper_class + '">' + status_text_img + '</span>';
            return status_text;
        }

        function wrapper_and_header_div(status, title, row_name, value, is_disabled, is_collapse) {
            d = document.createElement('div');
            d = $(d).addClass('report-row-wrapper');
            d.addClass('row-' + row_name);
            if (is_collapse != undefined) {
                if (!is_collapse) {
                    d.addClass('not-collapse');
                }
            }
            if (is_disabled) d.addClass('disabled-default');
            d_t = document.createElement('div');
            d_t = $(d_t).addClass('report-wrapper-title clearfix');
            if (is_disabled) d_t.addClass('disabled-default');
            d_t.append(title_status(status));
            d_t.append('<span class="title-row-title">' + title + '</span>');
            d_t.append('<span class="title-row-value">' + value + '</span>');
            d.append(d_t);
            d_v = document.createElement('div');
            $(d_v).addClass('report-wrapper-result');
            d.append(d_v);
            $('#report_wrapper').append(d);
            return d_v;
        }

        function get_inline_bar_html(elements) {
            bar_html = document.createElement('div');
            bar_html = $(bar_html).addClass('inline-bar');
            elements.forEach(function (el, id) {
                line_html = document.createElement('span');
                if (el.color) {
                    color_class = '';
                    switch (el.color) {
                    case 'red':
                        color_class = 'red-bar';
                        break;
                    case 'orange':
                    case 'yellow':
                        color_class = 'yellow-bar';
                        break;
                    case 'green':
                        color_class = 'green-bar';
                        break;
                    case 'white':
                        color_class = 'white-bar';
                        break;
                    }
                    $(line_html).addClass(color_class);
                }
                if (el.style) $(line_html).attr('style', el.style);
                if (el.absolute) $(line_html).addClass('bar-line-absolute');
                else {
                    $(line_html).addClass('bar-line');
                    // console.log(el.width);
                    $(line_html).width(parseFloat(el.width).toFixed(1) + '%');
                }
                bar_html.append(line_html);
            });
            return bar_html[0].outerHTML;
        }

        function is_3d_detected(json_data) {
            if (json_data.lnb_3d.hw_version > 0 && json_data.lnb_3d.alfa != 0 && json_data.lnb_3d.beta != 0 && json_data.lnb_3d.gamma != 0) {
                return true;
            }
            return false;
        }

        function check_lock(tp) {
            if (tp.std == undefined) tp.std = tp.nim_type;
            if (tp.fec == undefined && tp.mod == undefined && tp.std == undefined) {
                return false;
            }
            if (tp.fec == '' && tp.mod == '' && tp.std == '') {
                return false;
            }
            return true;
        }

        function show_value_or_novalue(value) {
            if (value == undefined || value == '') return no_val_1_1;
            return value;
        }

        function tp_name_to_td(tp) {
            if (+json_data.common_param[0].freq < 30000) { // sat mode only
                return tp.freq + ' ' + tp.polarity + ' ' + tp.sr;
            }
            else if (+json_data.common_param[0].sr < 100) { // ter mode
                return tp.freq.toString().slice(0, -3) + '.' + tp.freq.toString().slice(-3) + '  (' + tp.sr + ')';
            };
            return tp.freq.toString().slice(0, -3) + '.' + tp.freq.toString().slice(-3) + '  (' + tp.sr + ')';
        }

        function get_min_max_text(value, min, max) {
            min_max_text = '';
            // console.log(value, min, max);
            if (min == max) return min_max_text;
            if (value == min && min != undefined) {
                min_max_text = '<span class="min-span">Min</span>'
            }
            if (value == max && max != undefined) {
                min_max_text = '<span class="max-span">Max</span>'
            }
            return min_max_text;
        }

        function check_psu_val1(value) {
            limits = global_settings_limits.limits.psu.v;
            if (check_bad(value, limits.bad_1, limits.bad_2)) {
                return bad_int_val;
            }
            else if (check_good(value, limits.good_1, limits.good_2, limits.good_3, limits.good_4)) {
                return good_int_val;
            }
            else if (check_fine(value, limits.fine_1, limits.fine_2)) {
                return fine_int_val;
            }
        }

        function check_psu_val2(value) {
            limits = global_settings_limits.limits.psu.w;
            if (value > limits.bad) {
                return bad_int_val;
            }
            else if (value >= limits.fine && value < limits.good) {
                return good_int_val;
            }
            else if (value < limits.fine) {
                return fine_int_val;
            }
        }
        //======================================================================================
        function psu_html(json_data) {
            var te_ = '<table><tbody>';
            //----------------------------------------------------------------------------
            function params_to_line(value) {
                limits = global_settings_limits.limits;
                bar_l = limits.psu.v.bar_length;
                l1 = limits.psu.v.bad_1;
                l2 = limits.psu.v.good_2;
                l3 = limits.psu.v.fine_2;
                l4 = limits.psu.v.good_4;
                w1 = ((l1 * 100) / (bar_l)).toFixed(1);
                w2 = ((l2 * 100) / (bar_l)).toFixed(1) - w1;
                w3 = ((l3 * 100) / (bar_l)).toFixed(1) - w2 - w1;
                w4 = ((l4 * 100) / (bar_l)).toFixed(1) - w3 - w2 - w1;
                w_l = ((value * 100) / (bar_l));
                return [
                    {
                        color: "red",
                        width: w1
          }
                    , {
                        color: "yellow",
                        width: w2
          }
                    , {
                        color: "green",
                        width: w3
          }
                    , {
                        color: "yellow",
                        width: w4
          }
                    , {
                        color: "red",
                        width: (100 - w1 - w2 - w3 - w4)
          }
                    , {
                        color: "white",
                        absolute: true,
                        style: "left: " + w_l + "%;"
          }
        ];
            }
            //----------------------------------------------------------------
            function params_to_line2(value) {
                limits = global_settings_limits.limits;
                bar_l = limits.psu.w.bar_length;
                l1 = limits.psu.w.fine;
                l2 = limits.psu.w.good;
                l3 = limits.psu.w.bad;
                w1 = ((l1 * 100) / (bar_l));
                w2 = ((l2 * 100) / (bar_l)) - w1;
                w3 = 100 - w2 - w1;
                w_l = ((value * 100) / (bar_l));
                return [
                    {
                        color: "green",
                        width: w1.toFixed(1)
          }
                    , {
                        color: "yellow",
                        width: w2.toFixed(1)
          }
                    , {
                        color: "red",
                        width: w3.toFixed(1)
          }
                    , {
                        color: "white",
                        absolute: true,
                        style: "left: " + w_l + "%;"
          }
        ];
            }
            var min = 10000,
                max = -10000;
            json_data.common_param.forEach(function (el, id) {
                if (el.psu_v < min) min = el.psu_v;
                if (el.psu_v > max) max = el.psu_v;
            });
            if (min == 10000) min = 0;
            if (max == -10000) max = 0;
            //--------------------------------------------------------
            var min1 = 10000,
                max1 = -10000,
                min2 = 10000,
                max2 = -10000,
                min_1 = 10000,
                max_1 = -10000,
                min_2 = 10000,
                max_2 = -10000;
            json_data.common_param.forEach(function (el, id) {
                if (el.polarity == 'V') {
                    if (el.lnb_v * el.lnb_ma < min1) {
                        min1 = el.lnb_v * el.lnb_ma;
                    }
                    if (el.lnb_v * el.lnb_ma > max1) {
                        max1 = el.lnb_v * el.lnb_ma;
                    }
                }
                else {
                    if (el.lnb_v * el.lnb_ma < min2) {
                        min2 = el.lnb_v * el.lnb_ma;
                    }
                    if (el.lnb_v * el.lnb_ma > max2) {
                        max2 = el.lnb_v * el.lnb_ma;
                    }
                }
            });
            if (min1 == 10000) min1 = 0;
            if (max1 == -10000) max1 = 0;
            if (min2 == 10000) min2 = 0;
            if (max2 == -10000) max2 = 0;
            /*    if (min_2 == 10000 && min2 == 10000) {
                min_2 = 0;
                min2 = 0;
            }
            if (min_1 == 10000 && min1 == 10000) {
                min_1 = 0;
                min1 = 0;
            }
            if (max_2 == -10000 && max2 == -10000) {
                max_2 = 0;
                max2 = 0;
            }
            if (max_1 == -10000 && max1 == -10000) {
                max_1 = 0;
                max1 = 0;
            }*/
            line1 = get_inline_bar_html(params_to_line(min));
            te_ = te_ + '<tr><td class="border-td">PSU Min, V</td><td class="position-relative">' + line1 + '</td><td>' + min.toFixed(1) + '</td></tr>';
            //
            line1 = get_inline_bar_html(params_to_line(max));
            te_ = te_ + '<tr><td class="border-td">PSU Max, V</td><td class="position-relative">' + line1 + '</td><td>' + min.toFixed(1) + '</td></tr>';
            //-----------------------------------------------------------------------------------
            line1 = get_inline_bar_html(params_to_line2(min1 / 1000));
            te_ = te_ + '<tr><td class="border-td">LNB V Min, Watt</td><td class="position-relative">' + line1 + '</td><td>' + (min1 / 1000).toFixed(1) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line2(max1 / 1000));
            te_ = te_ + '<tr><td class="border-td">LNB V Max, watt</td><td class="position-relative">' + line1 + '</td><td>' + (max1 / 1000).toFixed(1) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line2(min2 / 1000));
            te_ = te_ + '<tr><td class="border-td">LNB H Min, Watt</td><td class="position-relative">' + line1 + '</td><td>' + (min2 / 1000).toFixed(1) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line2(max2 / 1000));
            te_ = te_ + '<tr><td class="border-td">LNB H Max, Watt</td><td class="position-relative">' + line1 + '</td><td>' + (max2 / 1000).toFixed(1) + '</td></tr>';
            te_ = te_ + '</tbody></table>';
            //
            status_type = get_text_status_by_int([check_psu_val1(min), check_psu_val2(max1 / 1000)
            , check_psu_val2(max2 / 1000)]);
            //
            result_wrap = wrapper_and_header_div(status_type, 'PSU, V', 'psu-v', min.toFixed(1));
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }

        function check_lnb_v_value(value, polarization) {
            status_type = bad_int_val;
            b1_v = limits.lnb.v.v.bad_1;
            b2_v = limits.lnb.v.v.bad_2;
            b1_h = limits.lnb.v.h.bad_1;
            b2_h = limits.lnb.v.h.bad_2;
            g1_v = limits.lnb.v.v.good_1;
            g2_v = limits.lnb.v.v.good_2;
            g3_v = limits.lnb.v.v.good_3;
            g4_v = limits.lnb.v.v.good_4;
            g1_h = limits.lnb.v.h.good_1;
            g2_h = limits.lnb.v.h.good_2;
            g3_h = limits.lnb.v.h.good_3;
            g4_h = limits.lnb.v.h.good_4;
            f1_v = limits.lnb.v.v.fine_1;
            f2_v = limits.lnb.v.v.fine_2;
            f1_h = limits.lnb.v.h.fine_1;
            f2_h = limits.lnb.v.h.fine_2;
            if (polarization == 'v') {
                if (check_bad(value, b1_v, b2_v)) {
                    status_type = bad_int_val;
                }
                else if (check_good(value, g1_v, g2_v, g3_v, g4_v)) {
                    status_type = good_int_val;
                }
                else if (check_fine(value, f1_v, f2_v)) {
                    status_type = fine_int_val;
                }
            }
            else {
                if (check_bad(value, b1_h, b2_h)) {
                    status_type = bad_int_val;
                }
                else if (check_good(value, g1_h, g2_h, g3_h, g4_h)) {
                    status_type = good_int_val;
                }
                else if (check_fine(value, f1_h, f2_h)) {
                    status_type = fine_int_val;
                }
            }
            return status_type;
        }

        function check_lnb_v_values(min, max, polarization) {
            return [check_lm_value(min, polarization), check_lm_value(max, polarization)];
        }

        function lnb_v_html(json_data) {
            var min_1 = 10000,
                min_2 = 10000,
                max_1 = -10000,
                max_2 = -10000;
            json_data.common_param.forEach(function (el, id) {
                if (el.polarity == 'V') {
                    if (el.lnb_v < min_1) {
                        min_1 = el.lnb_v;
                    }
                    if (el.lnb_v > max_1) {
                        max_1 = el.lnb_v;
                    }
                }
                else {
                    if (el.lnb_v < min_2) {
                        min_2 = el.lnb_v;
                    }
                    if (el.lnb_v > max_2) {
                        max_2 = el.lnb_v;
                    }
                }
            });
            if (min_1 == 10000) min_1 = 0;
            if (max_1 == -10000) max_1 = 0;
            if (min_2 == 10000) min_2 = 0;
            if (max_2 == -10000) max_2 = 0;
            var te_ = '<div class="lnb-v-wrapper"><table><tbody>';

            function params_to_line(polarity, value) {
                limits = global_settings_limits.limits;
                bar_l = limits.lnb.v.bar_length;
                b_min = global_settings_limits.limits.lnb.v.bar_minimal;
                value -= b_min;
                if (value > bar_l) value = bar_l;
                if (value < 0) value = 0;
                l1 = limits.lnb.v[polarity].bad_1 - b_min;
                l2 = limits.lnb.v[polarity].good_2 - b_min;
                l3 = limits.lnb.v[polarity].fine_2 - b_min;
                l4 = limits.lnb.v[polarity].good_4 - b_min;
                w1 = (l1 * 100) / (bar_l);
                w2 = (l2 * 100) / (bar_l) - w1;
                w3 = (l3 * 100) / (bar_l) - w2 - w1;
                w4 = (l4 * 100) / (bar_l) - w3 - w2 - w1;
                // console.log(value,bar_l);
                w_l = ((value * 100) / (bar_l)).toFixed(1);
                return [
                    {
                        color: "red",
                        width: w1
          }
                    , {
                        color: "yellow",
                        width: w2
          }
                    , {
                        color: "green",
                        width: w3
          }
                    , {
                        color: "yellow",
                        width: w4
          }
                    , {
                        color: "red",
                        width: (100 - w1 - w2 - w3 - w4)
          }
                    , {
                        color: "white",
                        absolute: true,
                        style: "left:" + w_l + "%;"
          }
        ];
            }
            b_l = global_settings_limits.limits.lnb.v.bar_length;
            v1 = global_settings_limits.limits.lnb.v.vertical_line;
            left_1 = ((v1 - global_settings_limits.limits.lnb.v.bar_minimal) * 100) / (b_l);
            line1 = get_inline_bar_html(params_to_line('v', min_1));
            te_ = te_ + '<tr><td class="border-td ' + td_status_by_int(check_lnb_v_values(min_1, 'v')) + '">LNB V: Min</td><td class="position-relative"><div class="vertical-line line-1" style="left: ' + left_1 + '%;"></div>' + '<div class="vertical-line-text" style="left: ' + left_1 + '%;">' + v1 + '</div>' + line1 + '</td><td>' + min_1.toFixed(1) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line('v', max_1));
            te_ = te_ + '<tr><td class="border-td ' + td_status_by_int(check_lnb_v_values(max_1, 'v')) + '">LNB V: Max</td><td>' + line1 + '</td><td>' + max_1.toFixed(1) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line('h', min_2));
            te_ = te_ + '<tr><td class="border-td ' + td_status_by_int(check_lnb_v_values(min_2, 'h')) + '">LNB H: Min</td><td class="position-relative">' + line1 + '</td><td>' + min_2.toFixed(1) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line('h', max_2));
            te_ = te_ + '<tr><td class="border-td ' + td_status_by_int(check_lnb_v_values(max_2, 'h')) + '">LNB H: Max</td><td>' + line1 + '</td><td>' + max_2.toFixed(1) + '</td></tr>';
            te_ = te_ + '</tbody></table></div>';
            status_type_1 = check_lnb_v_values(min_1, max_1, 'v');
            status_type_2 = check_lnb_v_values(min_2, max_2, 'h');
            status_type = get_text_status_by_int([status_type_1[0], status_type_1[1], status_type_2[0], status_type_2[1]]);
            result_wrap = wrapper_and_header_div(status_type, 'LNB V:H, V', 'lnb-v', min_1.toFixed(1) + ':' + min_2.toFixed(1));
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }

        function check_lnb_ma_value(value) {
            status_type = bad_int_val;
            if (check_bad(value, limits.lnb.i.v.bad_1, limits.lnb.i.v.bad_2)) {
                status_type = bad_int_val;
            }
            else if (check_good(value, limits.lnb.i.v.good_1, limits.lnb.i.v.good_2, limits.lnb.i.v.good_3, limits.lnb.i.v.good_4)
                // (min_1>=limits.lnb.i.v.good_1&&min_1<limits.lnb.i.v.good_2)||(min_2>=limits.lnb.i.h.good_1&&min_2<limits.lnb.i.h.good_2)
                // ||
                // (min_1>=limits.lnb.i.v.good_3&&min_1<limits.lnb.i.v.good_4)||(min_2>=limits.lnb.i.h.good_3&&min_2<limits.lnb.i.h.good_4)
            ) {
                status_type = good_int_val;
            }
            else if (check_fine(value, limits.lnb.i.v.fine_1, limits.lnb.i.v.fine_2)
                // (min_1>=limits.lnb.i.v.fine_1&&min_1<limits.lnb.i.v.fine_2)||(min_2>=limits.lnb.i.h.fine_1&&min_2<limits.lnb.i.h.fine_2)
            ) {
                status_type = fine_int_val;
            }
            return status_type;
        }

        function check_lnb_ma_values(min, max) {
            return [check_lnb_ma_value(min), check_lnb_ma_value(max)];
        }

        function lnb_ma_html(json_data) {
            var min_1 = 10000,
                min_2 = 10000,
                max_1 = -10000,
                max_2 = -10000;
            json_data.common_param.forEach(function (el, id) {
                if (el.polarity == 'V') {
                    if (el.lnb_ma < min_1) {
                        min_1 = el.lnb_ma;
                    }
                    if (el.lnb_ma > max_1) {
                        max_1 = el.lnb_ma;
                    }
                }
                else {
                    if (el.lnb_ma < min_2) {
                        min_2 = el.lnb_ma;
                    }
                    if (el.lnb_ma > max_2) {
                        max_2 = el.lnb_ma;
                    }
                }
            });
            if (min_1 == 10000) min_1 = 0;
            if (max_1 == -10000) max_1 = 0;
            if (min_2 == 10000) min_2 = 0;
            if (max_2 == -10000) max_2 = 0;
            var te_ = '<div class="lnb-ma-wrapper"><table><tbody>';

            function params_to_line(polarity, value) {
                limits = global_settings_limits.limits;
                bar_l = limits.lnb.i.bar_length;
                if (value > bar_l) value = bar_l;
                if (value < 0) value = 0;
                l1 = limits.lnb.i[polarity].bad_1;
                l2 = limits.lnb.i[polarity].good_2;
                l3 = limits.lnb.i[polarity].fine_2;
                l4 = limits.lnb.i[polarity].good_4;
                w1 = (l1 * 100) / (bar_l);
                w2 = (l2 * 100) / (bar_l) - w1;
                w3 = (l3 * 100) / (bar_l) - w2 - w1;
                w4 = (l4 * 100) / (bar_l) - w3 - w2 - w1;
                w_l = ((value * 100) / (bar_l)).toFixed(1);
                return [
                    {
                        color: "red",
                        width: w1
          }
                    , {
                        color: "yellow",
                        width: w2
          }
                    , {
                        color: "green",
                        width: w3
          }
                    , {
                        color: "yellow",
                        width: w4
          }
                    , {
                        color: "red",
                        width: (100 - w1 - w2 - w3 - w4)
          }
                    , {
                        color: "white",
                        absolute: true,
                        style: "left:" + w_l + "%;"
          }
        ];
            }
            b_l = global_settings_limits.limits.lnb.i.bar_length;
            v1 = global_settings_limits.limits.lnb.i.v.vertical_line;
            v2 = global_settings_limits.limits.lnb.i.h.vertical_line;
            left_1 = (v1 * 100) / (b_l);
            left_2 = (v2 * 100) / (b_l);
            line1 = get_inline_bar_html(params_to_line('v', min_1));
            te_ = te_ + '<tr><td class="border-td">LNB V: Min</td><td class="position-relative"><div class="vertical-line line-1" style="left: ' + left_1 + '%;"></div>' + '<div class="vertical-line-text" style="left: ' + left_1 + '%;">' + v1 + '</div>' + line1 + '</td><td>' + min_1.toFixed(0) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line('v', max_1));
            te_ = te_ + '<tr><td class="border-td">LNB V: Max</td><td>' + line1 + '</td><td>' + max_1.toFixed(0) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line('h', min_2));
            te_ = te_ + '<tr><td class="border-td">LNB H: Min</td><td class="position-relative"><div class="vertical-line line-2" style="left: ' + left_2 + '%;"></div>' + '<div class="vertical-line-text" style="left: ' + left_2 + '%;">' + v2 + '</div>' + line1 + '</td><td>' + min_2.toFixed(0) + '</td></tr>';
            line1 = get_inline_bar_html(params_to_line('h', max_2));
            te_ = te_ + '<tr><td class="border-td">LNB H: Max</td><td>' + line1 + '</td><td>' + max_2.toFixed(0) + '</td></tr>';
            te_ = te_ + '</tbody></table></div>';
            /* add status type */
            polarization = 'v';
            status_type_1 = check_lnb_ma_values(min_1, max_1);
            polarization = 'h';
            status_type_2 = check_lnb_ma_values(min_2, max_2);
            status_type = get_text_status_by_int([status_type_1[0], status_type_1[1], status_type_2[0], status_type_2[1]]);
            result_wrap = wrapper_and_header_div(status_type, 'LNB V:H, mA', 'lnb-ma', min_1.toFixed(0) + ':' + min_2.toFixed(0));
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }

        function protocol_3d_html(json_data) {
            if (is_3d_detected(json_data)) {
                status = 'fine';
                value = '1.01';
                result_wrap = wrapper_and_header_div(status, '3D Protocol v.', '3d-protocol', value, false, false);
            }
            else {
                status = 'bad';
                value = no_val_1_2;
            }
        }

        function check_lnb_3d_value(value, polarization) {
            status = bad_int_val;
            limits = global_settings_limits.limits;
            if (check_bad(value, limits.lnb['3d'][polarization].bad_1, limits.lnb['3d'][polarization].bad_2)) {
                status = bad_int_val;
            }
            else if (check_good(value, limits.lnb['3d'][polarization].good_1, limits.lnb['3d'][polarization].good_2, limits.lnb['3d'][polarization].good_3, limits.lnb['3d'][polarization].good_4)) {
                status = good_int_val;
            }
            else if (check_fine(value, limits.lnb['3d'][polarization].fine_1, limits.lnb['3d'][polarization].fine_2)) {
                status = fine_int_val;
            }
            return status;
        }

        function check_lnb_3d_value_drop(value, polarization) {
            status = bad_int_val;
            limits = global_settings_limits.limits;
            if (value > limits.lnb['3d'][polarization].bad) {
                status = bad_int_val;
            }
            else if (value >= limits.lnb['3d'].drop[polarization].good_1 && value < limits.lnb['3d'].drop[polarization].good_2) {
                status = good_int_val;
            }
            else if (value < limits.lnb['3d'].drop[polarization].fine) {
                status = fine_int_val;
            }
            return status;
        }

        function lnb_3d_html(json_data) {
            // var te_ = '';
            if (is_3d_detected(json_data)) {
                var te_ = '<div class="lnb-3d-v-wrapper"><table><tbody>';

                function params_to_line(polarity, value) {
                    limits = global_settings_limits.limits;
                    bar_l = limits.lnb['3d'].bar_length;
                    b_min = global_settings_limits.limits.lnb['3d'].bar_minimal;
                    value -= b_min;
                    if (value > bar_l) value = bar_l;
                    if (value < 0) value = 0;
                    l1 = limits.lnb['3d'][polarity].bad_1 - b_min;
                    l2 = limits.lnb['3d'][polarity].good_2 - b_min;
                    l3 = limits.lnb['3d'][polarity].fine_2 - b_min;
                    l4 = limits.lnb['3d'][polarity].good_4 - b_min;
                    w1 = (l1 * 100) / (bar_l);
                    w2 = (l2 * 100) / (bar_l) - w1;
                    w3 = (l3 * 100) / (bar_l) - w2 - w1;
                    w4 = (l4 * 100) / (bar_l) - w3 - w2 - w1;
                    // console.log(value,bar_l);
                    w_l = ((value * 100) / (bar_l)).toFixed(1);
                    return [
                        {
                            color: "red",
                            width: w1
            }
                        , {
                            color: "yellow",
                            width: w2
            }
                        , {
                            color: "green",
                            width: w3
            }
                        , {
                            color: "yellow",
                            width: w4
            }
                        , {
                            color: "red",
                            width: (100 - w1 - w2 - w3 - w4)
            }
                        , {
                            color: "white",
                            absolute: true,
                            style: "left:" + w_l + "%;"
            }
          ];
                }

                function params_to_line2(polarity, value) {
                    limits = global_settings_limits.limits;
                    bar_l = limits.lnb['3d'].drop.bar_length;
                    if (value > bar_l) value = bar_l;
                    if (value < 0) value = 0;
                    l1 = limits.lnb['3d'].drop[polarity].fine;
                    l2 = limits.lnb['3d'].drop[polarity].good_2;
                    l3 = limits.lnb['3d'].drop[polarity].bad;
                    w1 = (l1 * 100) / (bar_l);
                    w2 = (l2 * 100) / (bar_l) - w1;
                    w3 = (l3 * 100) / (bar_l) - w2 - w1;
                    w_l = (value * 100) / (bar_l);
                    return [
                        {
                            color: "green",
                            width: w1
            }
                        , {
                            color: "yellow",
                            width: w2
            }
                        , {
                            color: "red",
                            width: w3
            }
                        , {
                            color: "white",
                            absolute: true,
                            style: "left:" + w_l + "%;"
            }
          ];
                }
                b_l = global_settings_limits.limits.lnb['3d'].bar_length;
                v1 = global_settings_limits.limits.lnb['3d'].vertical_line;
                left_1 = ((v1 - global_settings_limits.limits.lnb['3d'].bar_minimal) * 100) / (b_l);
                min_1 = json_data.lnb_3d.stb_v / 1000;
                min_2 = json_data.lnb_3d.stb_h / 1000;
                max_1 = json_data.lnb_3d.lnb_v / 1000;
                max_2 = json_data.lnb_3d.lnb_h / 1000;
                lnb_v_drop = min_1 - max_1;
                lnb_h_drop = min_2 - max_2;
                min_1_v = check_lnb_3d_value(min_1, 'v');
                max_1_v = check_lnb_3d_value(max_1, 'v');
                min_2_h = check_lnb_3d_value(min_2, 'h');
                max_2_h = check_lnb_3d_value(max_2, 'h');
                lnb_v_drop_ = check_lnb_3d_value_drop(lnb_v_drop, 'v');
                lnb_h_drop_ = check_lnb_3d_value_drop(lnb_h_drop, 'h');
                line1 = get_inline_bar_html(params_to_line('v', min_1));
                er_ = '';
                if (min_1_v != 0) er_ = ' error-td error-background-' + get_text_status_by_int([min_1_v]);
                te_ = te_ + '<tr><td class="border-td' + er_ + '">STB LNB V</td><td class="position-relative"><div class="vertical-line line-1" style="left: ' + left_1 + '%;"></div>' + '<div class="vertical-line-text" style="left: ' + left_1 + '%;">' + v1 + '</div>' + line1 + '</td><td>' + min_1.toFixed(1) + '</td></tr>';
                line1 = get_inline_bar_html(params_to_line('v', max_1));
                er_ = '';
                if (max_1_v != 0) er_ = ' error-td error-background-' + get_text_status_by_int([max_1_v]);
                te_ = te_ + '<tr><td class="border-td' + er_ + '">3D LNB V</td><td>' + line1 + '</td><td>' + max_1.toFixed(1) + '</td></tr>';
                line1 = get_inline_bar_html(params_to_line('h', min_2));
                er_ = '';
                if (min_2_h != 0) er_ = ' error-td error-background-' + get_text_status_by_int([min_2_h]);
                te_ = te_ + '<tr><td class="border-td' + er_ + '">STB LNB H</td><td>' + line1 + '</td><td>' + min_2.toFixed(1) + '</td></tr>';
                line1 = get_inline_bar_html(params_to_line('h', max_2));
                er_ = '';
                if (max_2_h != 0) er_ = ' error-td error-background-' + get_text_status_by_int([max_2_h]);
                te_ = te_ + '<tr><td class="border-td' + er_ + '">3D LNB H</td><td>' + line1 + '</td><td>' + max_2.toFixed(1) + '</td></tr>';
                line1 = get_inline_bar_html(params_to_line2('v', lnb_v_drop));
                er_ = '';
                if (lnb_v_drop_ != 0) er_ = ' error-td error-background-' + get_text_status_by_int([lnb_v_drop_]);
                te_ = te_ + '<tr><td class="border-td' + er_ + '">LNB V drop</td><td>' + line1 + '</td><td>' + lnb_v_drop.toFixed(1) + '</td></tr>';
                line1 = get_inline_bar_html(params_to_line2('h', lnb_h_drop));
                er_ = '';
                if (lnb_h_drop_ != 0) er_ = ' error-td error-background-' + get_text_status_by_int([lnb_h_drop_]);
                te_ = te_ + '<tr><td class="border-td' + er_ + '">LNB H drop</td><td>' + line1 + '</td><td>' + lnb_h_drop.toFixed(1) + '</td></tr>';
                te_ = te_ + '</tbody></table></div>';
                status = get_text_status_by_int([
          min_1_v
          , max_1_v
          , min_2_h
          , max_2_h
          , lnb_v_drop_
          , lnb_h_drop_
        ]);
                // ' error-td error-background-' + get_text_status_by_int([rsii_v, cnr_v, lm_v, pe_v, err_c_v]);
                result_wrap = wrapper_and_header_div(status, '3D LNB, V', '3d-lnb', min_1.toFixed(1) + ':' + min_2.toFixed(1));
                result_wrap = $(result_wrap);
                result_wrap.append(te_);
            }
            else {
                // result_wrap = wrapper_and_header_div('bad', '3D LNB, V', '3d-lnb', no_val_2_2, true, false);
            }
        }

        function check_err_3d_value(value, type) {
            limits_ = global_settings_limits.limits;
            status_type = bad_int_val;
            // console.log(
            //   value,
            //   limits_['3d_err'][type].bad_1, limits_['3d_err'][type].bad_2,
            //   limits_['3d_err'][type].good_1, limits_['3d_err'][type].good_2, limits_['3d_err'][type].good_3, limits_['3d_err'][type].good_4,
            //   limits_['3d_err'][type].fine_1, limits_['3d_err'][type].fine_2,
            //   value<limits_['3d_err'][type].bad_1, value>limits_['3d_err'][type].bad_2
            // );
            if (check_bad(value, limits_['3d_err'][type].bad_1, limits_['3d_err'][type].bad_2)) {
                status_type = bad_int_val;
            }
            else if (check_good(value, limits_['3d_err'][type].good_1, limits_['3d_err'][type].good_2, limits_['3d_err'][type].good_3, limits_['3d_err'][type].good_4)) {
                status_type = good_int_val;
            }
            else if (check_fine(value, limits_['3d_err'][type].fine_1, limits_['3d_err'][type].fine_2)) {
                status_type = fine_int_val;
            }
            return status_type;
        }

        function err_3d_html(json_data) {
            if (is_3d_detected(json_data)) {
                version_3d = (json_data.lnb_3d.hw_version == 1) ? '0101' : '0000';
                alfa = parseFloat(json_data.lnb_3d.alfa);
                if (isNaN(alfa)) alfa = 0;
                beta = parseFloat(json_data.lnb_3d.beta);
                if (isNaN(beta)) beta = 0;
                gamma = parseFloat(json_data.lnb_3d.gamma);
                if (isNaN(gamma)) gamma = 0;
                latitude = 0;
                if (json_data.user.altitude != undefined && json_data.user.altitude != '') latitude = parseFloat(json_data.user.altitude);
                longitude = 0;
                if (json_data.user.longtitude != undefined && json_data.user.longtitude != '') longitude = parseFloat(json_data.user.longtitude);
                s_g = parseFloat(json_data.sat_position);
                if (json_data.sat_position[json_data.sat_position.length - 1] == 'W') {
                    s_g *= -1.0;
                }
                a = azimuth(s_g, latitude, longitude).toFixed(1);
                ev = elevation(s_g, latitude, longitude);
                p = tilt(s_g, latitude, longitude).toFixed(1);
                tilt_var = p;
                // console.log(ev);
                elevation_var = (ev == '< 1' ? 1 : ev);
                // console.log(elevation_var);
                // console.log(
                //   tilt_var,
                //   elevation_var,
                //   version_3d, alfa, beta, gamma
                // );
                antenna_smeshenie = (elevation_var - +alfa + elevation_delta_function_calculate(version_3d, alfa, beta, gamma, json_data.lnb_3d.correction.alfa) - json_data.dish.offset).toFixed(1);
                // if (+gamma < 0) beta = -180 - +beta;
                sckew_delta = -(tilt_var - +beta + sckew_delta_function_calculate(version_3d, alfa, beta, gamma, json_data.lnb_3d.correction.beta));
                sckew_delta_upd = sckew_delta;
                if (sckew_delta < -8) sckew_delta_upd = -8;
                if (sckew_delta > 8) sckew_delta_upd = 8;
                /* elevation */
                elevation_delta = +(json_data.dish.offset - (elevation_var - +alfa + elevation_delta_function_calculate(version_3d, alfa, beta, gamma, json_data.lnb_3d.correction.alfa))).toFixed(1);
                // console.log(elevation_delta, +elevation_var, alfa, (+antenna_smeshenie), version_3d, alfa, beta, gamma, json_data.lnb_3d.correction.alfa, elevation_delta_function_calculate(version_3d, alfa, beta, gamma, json_data.lnb_3d.correction.alfa));
                elevation_delta_upd = elevation_delta;
                if (elevation_delta < -8) elevation_delta_upd = -8;
                if (elevation_delta > 8) elevation_delta_upd = 8;
                // console.log(sckew_delta, sckew_delta_upd, elevation_delta, elevation_delta_upd);
                // sckew_delta_upd, elevation_delta_upd
                function params_to_line(value) {
                    limits = global_settings_limits.limits;
                    bar_l = 16;
                    w1 = 40.65;
                    w2 = 3.1;
                    w3 = 12.5;
                    w_l_1 = 0;
                    w_l_2 = 50;
                    // console.log(value);
                    w_l = ((Math.abs(value) * 100) / (bar_l));
                    // console.log(value, w_l);
                    if (value < 8) w_l_1 = (-50 + w_l).toFixed(1);
                    else w_l_2 = w_l.toFixed(1);
                    return [
                        {
                            color: "red",
                            width: w1
            }
                        , {
                            color: "yellow",
                            width: w2
            }
                        , {
                            color: "green",
                            width: w3
            }
                        , {
                            color: "yellow",
                            width: w2
            }
                        , {
                            color: "red",
                            width: w1
            }
                        , {
                            color: "white",
                            absolute: true,
                            style: "left:" + w_l_1 + "%; width: 50%;"
            }
                        , {
                            color: "white",
                            absolute: true,
                            style: "left:" + w_l_2 + "%; width: 50%;"
            }
          ];
                }

                function params_to_line2(value) {
                    limits = global_settings_limits.limits['3d_err'].vibration;
                    bar_l = limits.bar_length;
                    w1 = (limits.fine * 100) / bar_l;
                    w2 = ((limits.good_2 - limits.good_1) * 100) / bar_l;
                    w3 = ((bar_l - limits.bad) * 100) / bar_l;
                    if (value > bar_l) value = bar_l;
                    w_l = (value * 100) / (bar_l);
                    // console.log(
                    //   bar_l,
                    //   limits.fine,
                    //   limits.good_1,
                    //   limits.good_2,
                    //   limits.bad,
                    //   w1,
                    //   w2,
                    //   w3,
                    //   w_l
                    // );
                    return [
                        {
                            color: "green",
                            width: w1
            }
                        , {
                            color: "yellow",
                            width: w2
            }
                        , {
                            color: "red",
                            width: w3
            }
                        , {
                            color: "white",
                            absolute: true,
                            style: "left:" + w_l + "%;"
            }
          ];
                }
                var te_ = '<div class="err-3d-wrapper"><table><tbody>';
                if (longitude != 0 && latitude != 0) {
                    line1 = get_inline_bar_html(params_to_line((elevation_delta_upd + 8)));
                    te_ += '<tr>' + '<td class="border-td error-background-' + get_text_status_by_int([check_err_3d_value(elevation_delta_upd, 'elevation')]) + '">Elevation Err</td>' + '<td class="position-relative">' + '<div class="vertical-line" style=""></div>' + '<div class="vertical-line-text" style="">0</div>' + '' + line1 + '</td>' + '<td class="">' + elevation_delta.toFixed(1) + '</td>' + '</tr>';
                    line1 = get_inline_bar_html(params_to_line((sckew_delta_upd + 8)));
                    te_ += '<tr>' + '<td class="border-td error-background-' + get_text_status_by_int([check_err_3d_value(sckew_delta_upd, 'skew')]) + '">Skew Err</td>' + '<td class="">' + '' + line1 + '</td>' + '<td class="">' + sckew_delta.toFixed(1) + '</td>' + '</tr>';
                    elevation_delta = elevation_delta.toFixed(1);
                    sckew_delta = sckew_delta.toFixed(1);
                }
                else {
                    line1 = get_inline_bar_html(params_to_line((8)));
                    te_ += '<tr>' + '<td class="border-td error-background-bad">Elevation Err</td>' + '<td class="position-relative">' + '<div class="vertical-line" style=""></div>' + '<div class="vertical-line-text" style="">0</div>' + '' + line1 + '</td>' + '<td class="">' + no_val_1_1 + '</td>' + '</tr>';
                    line1 = get_inline_bar_html(params_to_line((8)));
                    te_ += '<tr>' + '<td class="border-td error-background-bad">Skew Err</td>' + '<td class="">' + '' + line1 + '</td>' + '<td class="">' + no_val_1_1 + '</td>' + '</tr>';
                    sckew_delta_upd = -50;
                    elevation_delta_upd = -50;
                    elevation_delta = no_val_1_1;
                    sckew_delta = no_val_1_1;
                }
                max_ripless = Math.max(json_data.lnb_3d.ripples.alfa, json_data.lnb_3d.ripples.beta, json_data.lnb_3d.ripples.gamma);
                // console.log(
                //   json_data.lnb_3d.ripples,
                //   max_ripless
                // );
                line1 = get_inline_bar_html(params_to_line2((max_ripless)));
                te_ += '<tr>' + '<td class="border-td error-background-' + get_text_status_by_int([check_err_3d_value(max_ripless, 'skew')]) + '">Vibration</td>' + '<td class="">' + '' + line1 + '</td>' + '<td class="">' + max_ripless.toFixed(1) + '</td>' + '</tr>';
                te_ = te_ + '</tbody></table></div>';
                status_type = get_text_status_by_int([check_err_3d_value(sckew_delta_upd, 'skew'), check_err_3d_value(elevation_delta_upd, 'elevation')]);
                r_div = wrapper_and_header_div(status_type, '3D Err, degree', '3d-err', elevation_delta + ':' + sckew_delta + ':' + max_ripless.toFixed(1));
                r_div = $(r_div);
                $(r_div).append(te_);
            }
            else {
                // r_div = wrapper_and_header_div('bad', '3D Err, degree', '3d-err', no_val_2_2, true, false);
            }
        }

        function arg_to_arr_correnction(arg, default_value) {
            if (default_value == undefined) default_value = 0;
            if (typeof arg == 'object') {
                while (arg.length < 3) arg.push(default_value);
            }
            else {
                arg = arg_to_arr_correnction([arg], default_value);
            }
            return arg;
        }

        function return_divergence_and_average_html(left_1, left_2, left_3, left_4, w1, w2, h_, v1, v2, left_3_is_px, average_left, average_left_p) {
            if (!left_3_is_px || left_3_is_px == undefined) left_3_is_px = 'px';
            if (average_left == undefined) average_left = true;
            if (!average_left_p || average_left_p == undefined) average_left_p = 0;
            left_1 = arg_to_arr_correnction(left_1);
            left_2 = arg_to_arr_correnction(left_2);
            left_3 = arg_to_arr_correnction(left_3);
            left_4 = arg_to_arr_correnction(left_4);
            w1 = arg_to_arr_correnction(w1);
            w2 = arg_to_arr_correnction(w2);
            var te_ = '';
            te_ = te_ + '<tr class="tr-divergence"><td class="border-td-new divergence"><span class="divergence-span">Divergence</span></td><td class="position-relative">' + '<div class="vertical-line black-line line-1" style="left: calc(' + left_1[0] + '% - ' + left_1[1] + 'px); height: ' + h_[0] + 'rem;"></div>' + '<div class="vertical-line black-line line-2" style="left: calc(' + left_2[0] + '% - ' + left_2[1] + 'px); height: ' + h_[0] + 'rem;"></div>' + '<span class="divergence-value" style="left: calc(' + left_2[0] + '% + 10px);">' + v1 + '</span>' + '<div class="inline-bar no-border"><span class="bar-line gray-bar border-black" style="width: calc(' + w1[0] + '% - ' + w1[1] + 'px);' + 'margin-left: calc(' + left_1[0] + '% - ' + left_1[2] + 'px);"></span></div></td>' + '<td></td></tr>';
            //
            te_ = te_ + '<tr class="tr-average"><td class="border-td-new average"><span class="average-span">Average</span></td><td class="position-relative">' + '<div class="vertical-line black-line line-3" style="left: ' + left_3[0] + left_3_is_px + '; height: ' + h_[1] + 'rem;"></div>' + '<div class="vertical-line black-line line-4" style="left: calc(' + left_4[0] + '% - ' + left_4[1] + 'px); height: ' + h_[1] + 'rem;"></div>' + '<span class="average-value" style="left: calc(' + left_4[0] + '% + 10px);">' + v2 + '</span>' + '<div class="inline-bar no-border"><span class="bar-line gray-bar  border-black" style="width: calc(' + w2[0] + '% - ' + w2[1] + 'px);' + (average_left == true ? '' : ' margin-left:' + average_left_p + ';') + '"></span></div></td>' + '<td></td></tr>';
            return te_;
        }

        function check_rssi_value(value) {
            limits = global_settings_limits.limits;
            if (check_bad(value, limits.signal.rssi.bad_1, limits.signal.rssi.bad_2)) {
                status_type = bad_int_val;
            }
            else if (check_good(value, limits.signal.rssi.good_1, limits.signal.rssi.good_2, limits.signal.rssi.good_3, limits.signal.rssi.good_4)) {
                status_type = good_int_val;
            }
            else if (check_fine(value, limits.signal.rssi.fine_1, limits.signal.rssi.fine_2)) {
                status_type = fine_int_val;
            }
            return status_type;
        }

        function check_rssi_values() {
            return check_values(check_rssi_value, arguments);
        }

        function rssi_html(json_data) {
            var te_ = '<div class="rssi-wrapper"><table><tbody>';

            function params_to_line(value) {
                limits = global_settings_limits.limits;
                bar_l = limits.signal.rssi.bar_length;
                bar_m = limits.signal.rssi.bar_minimal;
                bar_l = bar_l + bar_m;
                if (value > bar_l) value = bar_l;
                if (value < bar_m) value = bar_m;
                value = value - bar_m;
                l1 = limits.signal.rssi.bad_1;
                l2 = limits.signal.rssi.good_2;
                l3 = limits.signal.rssi.fine_2;
                l4 = limits.signal.rssi.good_4;
                w1 = ((l1 - bar_m) * 100) / (bar_l - bar_m);
                w2 = ((l2 - bar_m) * 100) / (bar_l - bar_m) - w1;
                w3 = ((l3 - bar_m) * 100) / (bar_l - bar_m) - w2 - w1;
                w4 = ((l4 - bar_m) * 100) / (bar_l - bar_m) - w3 - w2 - w1;
                w_l = (value * 100) / (bar_l - bar_m);
                // console.log(
                //   l1, l2, l3, l4,
                //   w1, w2, w3, w4, w_l, value
                // );
                return [{
                    color: "red",
                    width: w1.toFixed(1)
          }, {
                    color: "yellow",
                    width: w2.toFixed(1)
          }, {
                    color: "green",
                    width: w3.toFixed(1)
          }, {
                    color: "yellow",
                    width: w4.toFixed(1)
          }, {
                    color: "red",
                    width: (100 - w1 - w2 - w3 - w4).toFixed(1)
          }, {
                    color: "white",
                    absolute: true,
                    style: "left:" + w_l.toFixed(1) + "%;"
          }];
            }
            var min = 10000,
                max = -10000,
                v2 = 0;
            json_data.common_param.forEach(function (el, id) {
                if (el.rssi < min) min = el.rssi;
                if (el.rssi > max) max = el.rssi;
                v2 += el.rssi;
            });
            limits = global_settings_limits.limits;
            bar_m = limits.signal.rssi.bar_minimal;
            bar_l = limits.signal.rssi.bar_length;
            if (min == 10000) min = bar_m;
            if (max == -10000) max = bar_l + bar_m;
            if (json_data.common_param.length == 0) {
                v2 = 0
            }
            else {
                v2 = v2 / json_data.common_param.length
            };
            v1 = (max - min);
            b_l = global_settings_limits.limits.signal.rssi.bar_length;
            //v2 = (json_data.stats[2].rssi_db[0].average - 10).toFixed(0);
            w1 = (v1 * 100) / (b_l);
            w2 = ((v2 - bar_m) * 100) / (b_l);
            left_1 = ((min - bar_m) * 100) / (b_l);
            left_2 = ((max - bar_m) * 100) / (b_l);
            left_3 = 0.5;
            left_4 = w2;
            w1 = w1.toFixed(4);
            w2 = w2.toFixed(4);
            left_1 = left_1.toFixed(4);
            left_2 = left_2.toFixed(4);
            left_3 = left_3.toFixed(4);
            left_4 = left_4.toFixed(4);
            //----------------------------
            te_ += return_divergence_and_average_html([left_1, -0.5, 0], [left_2, 0.5, 0], left_3, [left_4, 0.5], [w1, 2], [w2, 2], [(json_data.common_param.length + 1) * 1.55 + 0.7, json_data.common_param.length * 1.55 + 0.7], v1.toFixed(0), v2.toFixed(0));
            json_data.common_param.forEach(function (el, id) {
                line1 = get_inline_bar_html(params_to_line(el.rssi));
                er_ = '';
                l_ = check_rssi_value(el.rssi);
                if (l_ != 0) er_ = ' error-background-' + get_text_status_by_int([l_]);
                te_ = te_ + '<tr><td class="border-td' + er_ + '">' + tp_name_to_td(el) + '</td><td class="position-relative">' + line1 + get_min_max_text(el.rssi, min, max) + '</td><td>' + el.rssi.toFixed(0) + '</td></tr>';
            });
            te_ = te_ + '</tbody></table></div>';
            status_type = check_rssi_values(min, max);
            result_wrap = wrapper_and_header_div(status_type, 'RSSI, dBuV', 'rssi', min.toFixed(0));
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }

        function spectrum_html(json_data) {
            //---------spectrum-------------------------------------------------------
            //"spectrum_crc": "CRC_ERROR"
            if (json_data.spectrum_crc == 'CRC_OK') {
                result_wrap = wrapper_and_header_div('spec', 'SPECTRUM, dBuV', 'spectrum', '');
                var te_ = '<div class="scale-wrapper"><div class="wrapper-filter">' + '<div class="filter-row-1"><label for="mult">Span:</label><input type="range" name="mult" id="mult" class="slider" min="0" max="4" value="0"> <span id="scale_val">1200MHz (Full)</span></div></div></div>' + '<div class="sp"><div id="spect_V">V</div><canvas id="graph_V"></canvas><br><div id="spect_H">H</div><canvas id="graph_H"></canvas><br><div id="spect_V22">V22</div><canvas id="graph_V22"></canvas><br><div id="spect_H22">H22</div><canvas id="graph_H22"></canvas></div>';
                result_wrap = $(result_wrap);
                result_wrap.append(te_);
                //--------------------------------------------------
                cc = document.getElementById("mult");
                if (cc == undefined) return;
                w = (1 - 3 / 100) * window.innerWidth; //document.documentElement.clientWidth - 20; //
                if (w > 800) {
                    cc.min = 1;
                    if (cc.value > 1) w = 6400 / Math.pow(2, 4 - cc.value);
                }
                else {
                    cc.min = 0;
                    if (cc.value > 0) w = 6400 / Math.pow(2, 4 - cc.value);
                }
                h = 960; //480;
                spec_out(json_data);
            }
            else {
                wrapper_and_header_div('', 'SPECTRUM, dBuV', 'spectrum', '', true);
            };
            dd = 'var json_data = ' + JSON.stringify(json_data) + '; spec_out(json_data); ';
            // console.log(dd);
        }

        function cross_polarization_html(json_data) {
            wrapper_and_header_div('', 'CROSS-POLARIZATION, dB', 'cross-polarization', '', true);
        }

        function interference_html(json_data) {
            wrapper_and_header_div('', 'INTERFERENCE, dB', 'interference', '', true);
        }

        function check_carrier_offset_value(value) {
            status_type = bad_int_val;
            limits = global_settings_limits.limits.signal.carrier_offset;
            if (check_bad(value, limits.bad_1, limits.bad_2)) {
                status_type = bad_int_val;
            }
            else if (check_good(value, limits.good_1, limits.good_2, limits.good_3, limits.good_4)) {
                status_type = fine_int_val;
                // status_type = good_int_val;
            }
            else if (check_fine(value, limits.fine_1, limits.fine_2)) {
                status_type = fine_int_val;
            }
            return status_type;
        }

        function check_carrier_offset_values() {
            return check_values(check_carrier_offset_value, arguments);
        }

        function carrier_offset_html(json_data) {
            function params_to_line(value) {
                limits = global_settings_limits.limits;
                bar_l = 20;
                w1 = 40;
                w2 = 20;
                // w3 = 12.5;
                w_l_1 = 0;
                w_l_2 = 50;
                // console.log(value);
                w_l = ((Math.abs(value) * 100) / (bar_l));
                // console.log(value, w_l);
                if (value < 10) {
                    w_l_1 = (-50 + w_l);
                }
                else {
                    w_l_2 = w_l;
                }
                return [{
                    color: "red",
                    width: w1
          }, {
                    color: "green",
                    width: w2
          }, {
                    color: "red",
                    width: w1
          }, {
                    color: "white",
                    absolute: true,
                    style: "left:" + w_l_1.toFixed(1) + "%; width: 50%;"
          }, {
                    color: "white",
                    absolute: true,
                    style: "left:" + w_l_2.toFixed(1) + "%; width: 50%;"
          }];
            }
            var te_ = '<div class="carrier-offset-wrapper"><table><tbody>';
            var min = 10000,
                max = -10000,
                no_lock = 0;
            json_data.common_param.forEach(function (el, id) {
                if (!check_lock(el)) {
                    no_lock++;
                    return;
                }
                if (el.offset < min) min = el.offset;
                if (el.offset > max) max = el.offset;
            });
            if (min == 10000 && max == -10000) {
                min = 0;
                max = 0;
            }
            offset = [min, max];
            average_val = average(offset);

            function average(nums) {
                return nums.reduce((a, b) => (a + b)) / nums.length;
            }
            min_ = min;
            if (min_ > 10) min_ = 10;
            if (min_ < -10) min_ = -10;
            max_ = max;
            if (max_ > 10) max_ = 10;
            if (max_ < -10) max_ = -10;
            // console.log(
            //   min_, max_
            // );
            if (min_ > 0) left_1 = (50 + ((min_ * 100) / (20))).toFixed(4);
            else left_1 = (50 - ((Math.abs(min_) * 100) / (20))).toFixed(4);
            if (max_ > 0) left_2 = (50 + ((max_ * 100) / (20))).toFixed(4);
            else left_2 = (50 - ((Math.abs(max_) * 100) / (20))).toFixed(4);
            min_max = (min_ + 10) - (max_ + 10);
            if (min_max > 20) min_max = 20;
            w1 = (Math.abs(min_max) * 100) / 20;
            w2 = Math.abs(average_val) * 100 / 20;
            if (average_val > 0) {
                left_3 = 50;
                left_4 = 50 + ((Math.abs(average_val) * 100) / (20));
            }
            else {
                left_3 = 50 - ((Math.abs(average_val) * 100) / (20));
                left_4 = 50;
            }
            // console.log(
            //   left_1,
            //   left_2,
            //   left_3,
            //   left_4,
            //   min, max, min_, max_, w1, w2
            // );
            //h_ = (json_data.tp_num + 2) * 100;
            h__ = (json_data.tp_num) * 100;
            if (no_lock != json_data.common_param.length) v1 = (Math.abs(min - max)).toFixed(1);
            else v1 = no_val_1_1;
            if (!average_val == 0) v2 = average_val.toFixed(1);
            else v2 = no_val_1_1;
            //----------------------
            te_ += return_divergence_and_average_html([left_1, -0.5, 0], [left_2, 0.5, 0], left_3, [left_4, 0.5], [w1, 2], [w2, 2], [(json_data.common_param.length + 1) * 1.55 + 0.7, json_data.common_param.length * 1.55 + 0.7], v1, v2, '%', false, left_3 + '%');
            json_data.common_param.forEach(function (el, id) {
                tp_name = tp_name_to_td(el);
                if (check_lock(el)) {
                    offset_ = el.offset;
                    if (offset_ > 10) offset_ = 10;
                    if (offset_ < -10) offset_ = -10;
                    line1 = get_inline_bar_html(params_to_line(offset_ + 10));
                    td_class_ = ' error-background-' + get_text_status_by_int([check_carrier_offset_value(el.offset)]);
                    min_max_text = get_min_max_text(el.offset, min, max);
                    val_ = el.offset.toFixed(1);
                }
                else {
                    line1 = get_inline_bar_html(params_to_line(10));
                    td_class_ = ' error-background-bad';
                    min_max_text = '';
                    val_ = no_val_1_1;
                }
                if (id != 0 && id != (json_data.common_param.length - 1)) te_ = te_ + '<tr><td class="border-td' + td_class_ + '">' + tp_name + '</td>' + '<td class="position-relative">' + line1 + min_max_text + '</td>' + '<td>' + val_ + '</td></tr>';
                else {
                    if (id == 0) {
                        te_ = te_ + '<tr><td class="border-td' + td_class_ + '">' + tp_name + '</td>' + '<td class="position-relative">' + '<div class="vertical-line" style="height: ' + (h__ - 32) + '%;"></div>' + '' + line1 + min_max_text + '</td><td>' + val_ + '</td></tr>';
                    }
                    else {
                        te_ = te_ + '<tr><td class="border-td' + td_class_ + '">' + tp_name + '</td>' + '<td class="position-relative">' + '<div class="vertical-line-text">0</div>' + '' + line1 + min_max_text + '</td><td>' + val_ + '</td></tr>';
                    }
                }
            });
            te_ = te_ + '</tbody></table></div>';
            // if(no_lock==json_data.common_param.length)
            if (no_lock > 0) status_type = check_carrier_offset_values([-10000, 10000]);
            else status_type = check_carrier_offset_values(min, max);
            if (no_lock == json_data.common_param.length) v_ = no_val_1_1;
            else v_ = Math.abs(min) > Math.abs(max) ? min : max;
            result_wrap = wrapper_and_header_div(status_type, 'Carrier offset, MHz', 'carrier-offset', v_);
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }

        function check_cnr_value(value) {
            limits_ = global_settings_limits.limits.signal.cnr;
            status_type = bad_int_val;
            // console.log(
            //   value,
            //   limits_.bad_1,
            //   limits_.fine_1,
            //   check_bad(value, limits_.bad_1),
            //   check_fine(value, limits_.fine_1)
            // );
            if (check_bad(value, limits_.bad_1)) {
                status_type = bad_int_val;
            }
            else if (check_fine(value, limits_.fine_1)) {
                status_type = fine_int_val;
            }
            return status_type;
        }

        function check_cnr_values() {
            return check_values(check_cnr_value, arguments);
        }

        function c_n_html(json_data) {
            var te_ = '<div class="cnr-wrapper"><table><tbody>';
            limits_ = global_settings_limits.limits.signal.cnr;
            el_name = 'cnr';
            var min = 10000,
                mi = 10000,
                max = -10000,
                ma = -10000,
                aver = 0,
                cnt_locked = 0;
            json_data.common_param.forEach(function (el, id) {
                if (el[el_name] < min) min = el[el_name];
                if (el[el_name] > max) max = el[el_name];
                if (el[el_name] < mi && el['nim_type'] != "") mi = el[el_name];
                if (el[el_name] > ma && el['nim_type'] != "") ma = el[el_name];
                if (el['nim_type'] != "") {
                    cnt_locked++;
                    aver += el[el_name]
                }
            });
            if (cnt_locked != 0) aver = +(aver / cnt_locked).toFixed(1);
            // console.log(v2, cnt_lockd, min, max);
            if (min == 10000) min = 0;
            if (max == -10000) max = 0;
            if (mi == 10000) mi = 0;
            if (ma == -10000) ma = 0;
            min_ = mi;
            v1 = +(ma - mi).toFixed(1);
            // v1 = json_data.stats[3].cn_db[3].divergence;
            v2 = aver;
            // v2 = json_data.stats[3].cn_db[0].average;
            function params_to_line(value, value_2) {
                bar_l = limits_.bar_length;
                if (+json_data.common_param[0].freq >= 30000) bar_l *= 2;
                if (value < 0) value = 0;
                if (value > bar_l) {
                    value_2 = value_2 - (value - bar_l);
                    value = bar_l;
                };
                w_l = +(100 * (value_2 / bar_l)).toFixed(1);
                w1 = +(100 * (value - value_2) / bar_l).toFixed(1);
                return [{
                    color: "red",
                    width: w1 + '%'
          }, {
                    color: "green",
                    width: w_l
          }, {
                    color: "white",
                    absolute: true,
                    style: "left:" + (w1 + w_l).toFixed(1) + "%;"
          }];
            }
            b_l = limits_.bar_length;
            if (+json_data.common_param[0].freq >= 30000) b_l *= 2;
            w1 = (v1 * 100) / (b_l);
            w2 = (v2 * 100) / (b_l);
            left_1 = (min_ * 100) / (b_l);
            left_2 = left_1 + w1;
            left_3 = 0.5;
            left_4 = w2;
            w1 = w1.toFixed(4);
            w2 = w2.toFixed(4);
            left_1 = left_1.toFixed(4);
            left_2 = left_2.toFixed(4);
            left_3 = left_3.toFixed(4);
            left_4 = left_4.toFixed(4);
            //--------------------------------
            te_ += return_divergence_and_average_html([left_1, -0.5, 0], [left_2, 0.5, 0], left_3, [left_4, 0.5], [w1, 2], [w2, 2], [(json_data.common_param.length + 1) * 1.55 + 0.7, json_data.common_param.length * 1.55 + 0.7], v1.toFixed(1), v2.toFixed(1));
            json_data.common_param.forEach(function (el, id) {
                line1 = get_inline_bar_html(params_to_line(el[el_name], el.lm_cnr));
                err = '';
                c_s = get_text_status_by_int([check_cnr_value(el[el_name])]);
                if (c_s != "fine") err = ' error-td error-background-' + c_s;
                te_ = te_ + '<tr><td class="border-td' + err + '">' + tp_name_to_td(el) + '</td>' + '<td class="position-relative">' + line1 + get_min_max_text(el[el_name], mi, max) + '</td><td>' + el[el_name].toFixed(1) + '</td></tr>';
            });
            te_ = te_ + '</tbody></table></div>';
            status_type = check_cnr_values(min, max);
            result_wrap = wrapper_and_header_div(status_type, 'C/N, dB', 'cnr', min);
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }
        //=========================================================================================
        function lm_check_status(value) {
            limits_ = global_settings_limits.limits.signal.lm_cnr;
            status_type = 'bad';
            if (check_bad(value, limits_.bad_1)) {
                status_type = 'bad';
            }
            else if (check_good(value, limits_.good_1, limits_.good_2)) {
                status_type = 'good';
            }
            else if (check_fine(value, limits_.fine_1)) {
                status_type = 'fine';
            }
            return status_type;
        }

        function check_lm_value(value) {
            limits_ = global_settings_limits.limits.signal.lm_cnr;
            status_type = bad_int_val;
            if (check_bad(value, limits_.bad_1)) {
                status_type = bad_int_val;
            }
            else if (check_good(value, limits_.good_1, limits_.good_2)) {
                status_type = good_int_val;
            }
            else if (check_fine(value, limits_.fine_1)) {
                status_type = fine_int_val;
            }
            return status_type;
        }

        function check_lm_values() {
            return check_values(check_lm_value, arguments);
        }

        function lm_html(json_data) {
            var te_ = '<div class="lm-cnr-wrapper"><table><tbody>';
            limits_ = global_settings_limits.limits.signal.lm_cnr;
            el_name = 'lm_cnr';
            var min = 10000,
                mi = 10000,
                max = -10000,
                ma = -10000,
                aver = 0,
                cnt_locked = 0;
            json_data.common_param.forEach(function (el, id) {
                if (el[el_name] < min) min = el[el_name];
                if (el[el_name] > max) max = el[el_name];
                if (el[el_name] < mi && el['nim_type'] != "") mi = el[el_name];
                if (el[el_name] > ma && el['nim_type'] != "") ma = el[el_name];
                if (el['nim_type'] != "") {
                    cnt_locked++;
                    aver += el[el_name]
                }
            });
            if (cnt_locked != 0) aver = +(aver / cnt_locked).toFixed(1);
            // console.log(v2, cnt_lockd, min, max);
            if (min == 10000) min = 0;
            if (max == -10000) max = 0;
            if (mi == 10000) mi = 0;
            if (ma == -10000) ma = 0;
            min_ = mi;
            //min_ = json_data.stats[4].lm_cn_db[1].min;
            v1 = +(ma - mi).toFixed(1);
            //v1 = json_data.stats[4].lm_cn_db[3].divergence;
            v2 = aver;
            //v2 = json_data.stats[4].lm_cn_db[0].average;
            //------------------------
            function params_to_line(value) {
                bar_l = limits_.bar_length;
                if (+json_data.common_param[0].freq >= 30000) bar_l = 20;
                if (value > bar_l) value = bar_l;
                if (value < 0) value = 0;
                l1 = limits_.bad_1;
                l2 = limits_.good_2;
                w1 = (l1 * 100) / (bar_l);
                w2 = (l2 * 100) / (bar_l) - w1;
                w_l = ((value * 100) / (bar_l)); //.toFixed(1);
                return [{
                    color: "red",
                    width: w1.toFixed(1)
          }, {
                    color: "yellow",
                    width: w2.toFixed(1)
          }, {
                    color: "green",
                    width: (100 - w1 - w2).toFixed(1)
          }, {
                    color: "white",
                    absolute: true,
                    style: "left:" + w_l.toFixed(1) + "%;"
          }];
            }
            //-------------------------
            b_l = limits_.bar_length;
            if (+json_data.common_param[0].freq >= 30000) b_l = 20;
            w1 = (v1 * 100) / (b_l);
            w2 = (v2 * 100) / (b_l);
            left_1 = (min_ * 100) / (b_l);
            left_2 = left_1 + w1;
            left_3 = 0.5;
            left_4 = w2;
            w1 = w1.toFixed(4);
            w2 = w2.toFixed(4);
            left_1 = left_1.toFixed(4);
            left_2 = left_2.toFixed(4);
            left_3 = left_3.toFixed(4);
            left_4 = left_4.toFixed(4);
            //----------------------------
            te_ += return_divergence_and_average_html([left_1, -0.5, 0], [left_2, 0.5, 0], left_3, [left_4, 0.5], [w1, 2], [w2, 2], [(json_data.common_param.length + 1) * 1.55 + 0.7, json_data.common_param.length * 1.55 + 0.7], v1.toFixed(1), v2.toFixed(1));
            var min = 10000,
                max = -10000;
            json_data.common_param.forEach(function (el, id) {
                if (el[el_name] < min) min = el[el_name];
                if (el[el_name] > max) max = el[el_name];
            });
            json_data.common_param.forEach(function (el, id) {
                line1 = get_inline_bar_html(params_to_line(el[el_name]));
                err = '';
                c_s = lm_check_status(el[el_name]);
                if (c_s != "fine") err = ' error-td error-background-' + c_s;
                te_ = te_ + '<tr><td class="border-td' + err + '">' + tp_name_to_td(el) + '</td>' + '<td class="position-relative">' + line1 + get_min_max_text(el[el_name], mi, max) + '</td><td>' + el[el_name].toFixed(1) + '</td></tr>';
            });
            status_type = check_lm_values(min, max);
            te_ = te_ + '</tbody></table></div>';
            result_wrap = wrapper_and_header_div(status_type, 'LM, dB', 'lm', min);
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }
        //================================================================================
        function pe_html(json_data) {
            var te_ = '<div class="pe-wrapper"><div class="wrapper-filter">' + '<div class="filter-row-2"><input type="checkbox" name="checkbox-2" id="checkbox-2"><label for="checkbox-2">Bad only</label></div>' + '<div class="filter-row-1"><input type="checkbox" name="checkbox-1" id="checkbox-1"><label for="checkbox-1">Locked only</label></div>' + '</div><table><tbody>';
            var max = 0,
                i__ = 0;
            json_data.common_param.forEach(function (el, id) {
                if (max < el.per) max = el.per;
                err = '';
                err_1 = ' td-fine'
                if (check_lock(el)) {
                    if (el.per > 0) {
                        err = ' error-td error-background-bad';
                        err_1 = ' error-td td-bad'
                    }
                    else i__++;
                }
                else {
                    err = ' error-td error-background-bad';
                    err_1 = ' error-td td-bad';
                    max = 10000;
                }
                //-----------------------------------------------------------------------
                tp_c_nums = 0;
                if (el.nim_type != "") tp_c_nums++;
                //console.log(el.nim_type, tp_c_nums);
                //------------------------------------------------------------------------
                te_ = te_ + '<tr class="' + (err == '' ? '' : 'tr-error') + ' ' + (tp_c_nums > 0 ? 'has-channels' : '') + '"><td class="border-td' + err + '">' + tp_name_to_td(el) + '</td><td class="position-relative border-td no-border"><div class="pe-row' + err_1 + '"></div></td></tr>';
            });
            te_ = te_ + '</tbody></table></div>';
            status_type = 'bad';
            if (max == 0) {
                status_type = 'fine';
            }
            result_wrap = wrapper_and_header_div(status_type, 'PE ' + fr + ', OK / Total ', 'pe ', i__ + ' / ' + json_data.common_param.length);
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }
        var mins_ = 3;
        //========================================================================
        function transponders_html(json_data) {
            offs = "";
            if (+json_data.common_param[0].freq < 30000) offs = "FEC Offset"; // sat mode
            if (+json_data.common_param[0].sr < 100) offs = "FEC"; // cable mode
            var te_ = '<div class="transponders-wrapper"><div class="wrapper-filter">' + '<div class="filter-row-2"><input type="checkbox" name="checkbox-2" id="checkbox-2"><label for="checkbox-2">Bad only</label></div>' + '<div class="filter-row-1"><input type="checkbox" name="checkbox-1" id="checkbox-1"><label for="checkbox-1">Locked only</label></div>' + '</div><table><tbody>';
            te_ += '<tr><td class="border-td"><div class="tp-name">' + fr + '</div></td>' + '<td><span class="trans-rssi">RSSI</span><br><span class="trans-rssi-r">dBuV</span></td>' + '<td colspan="3"><span class="trans-lock">LOCK</span><br><span class="trans-lock-r">Modulation ' + offs + '</span></td>' + '<td><span class="trans-cn">C/N</span><br><span class="trans-cn-r">dB</span></td>' + '<td><span class="trans-lm">LM</span><br><span class="trans-lm-r">dB</span></td>' + '<td><span class="trans-pe">PE</span></td></tr>';
            i__ = 0;
            json_data.common_param.forEach(function (el, id) {
                err = false;
                err_lvl = 0;
                err_per = ' td-fine';
                err_rssi = '';
                err_cnr = '';
                err_lm = '';
                if (check_lock(el)) {
                    pe_v = 0;
                    if (el.per > 0) {
                        err = true;
                        err_per = ' error-td td-bad';
                        pe_v = bad_int_val;
                    }
                    err_lock = 'td-fine';
                    err_c_v = check_carrier_offset_value(el.offset);
                    if (err_c_v != 0) err = true;
                    err_c_o = td_status_by_int(err_c_v);
                    if (el.nim_type == "S" || el.nim_type == "S2") el.offset = el.offset.toFixed(1);
                }
                else {
                    err = true;
                    err_per = ' error-td td-bad';
                    err_c_v = pe_v = bad_int_val;
                    err_c_o = td_status_by_int(err_c_v);
                    err_lock = 'td-bad';
                    el.offset = no_val_1_1;
                }
                rsii_v = check_rssi_value(el.rssi);
                if (rsii_v != 0) err = true;
                err_rssi = td_status_by_int(rsii_v);
                cnr_v = check_cnr_value(el.cnr);
                if (cnr_v != 0) err = true;
                err_cnr = td_status_by_int(cnr_v);
                lm_v = check_lm_value(el.lm_cnr);
                if (lm_v != 0) err = true;
                err_lm = td_status_by_int(lm_v);
                if (err) {
                    err = ' error-td error-background-' + get_text_status_by_int([rsii_v, cnr_v, lm_v, pe_v, err_c_v])
                }
                else {
                    err = '';
                    i__++
                };
                //-------------------------------------------------------------------
                tp_c_nums = 0;
                if (el.nim_type != "") tp_c_nums++;
                // console.log(el.nim_type, tp_c_nums);
                //--------------------------------------------------------------------
                offs = el.offset;
                if (+json_data.common_param[0].freq >= 30000) offs = "-.-"; // cable mode)
                te_ = te_ + '<tr class="' + (err == '' ? '' : 'tr-error') + ' ' + (tp_c_nums > 0 ? 'has-channels' : '') + '"><td class="border-td' + err + '"><div class="tp-name">' + tp_name_to_td(el) + '</div></td>' + '<td class="' + err_rssi + '"><div class="tp-value">' + el.rssi.toFixed(0) + '</div></td>' + '<td class="' + err_lock + '"><div class="tp-value">' + show_value_or_novalue(el.nim_type) + '</div></td>' + '<td class="' + err_lock + '"><div class="tp-value">' + show_value_or_novalue(el.mod) + '<br>' + show_value_or_novalue(el.fec) + '</div></td>' + '<td class="' + err_c_o + '"><div class="tp-value">' + offs + '</div></td>' + '<td class="' + err_cnr + '"><div class="tp-value">' + el.cnr.toFixed(1) + '</div></td>' + '<td class="' + err_lm + '"><div class="tp-value">' + el.lm_cnr.toFixed(1) + '</div></td>' + '<td class="position-relative border-td no-border"><div class="pe-row' + err_per + '"></div></td>' + '</tr>';
                // console.log([rsii_v, cnr_v, lm_v, pe_v, err_c_v])
                mins_ = Math.min.apply(Math, [rsii_v, cnr_v, lm_v, pe_v, err_c_v, mins_]);
                // console.log(mins_);
            });
            te_ = te_ + '</tbody></table></div>';
            status_type = get_text_status_by_int([mins_]);
            result_wrap = wrapper_and_header_div(status_type, fr + ', OK/Total ', 'transponders', i__ + '/' + json_data.common_param.length);
            result_wrap = $(result_wrap);
            result_wrap.append(te_);
        }
    });
})(jQuery);
