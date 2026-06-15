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
        'stb': {
            type: 'string',
            json_path: 'version.stb'
        },
        'base_struct': {
            type: 'string',
            json_path: 'version.base_struct'
        },
        'web-api': {
            type: 'string',
            json_path: 'version.web_api'
        }
    }
};
(function ($) {
    $(function () {
        var resiverSettings = {};
        //=============================================================================
        function showUploadProgress() {
            $('#degub-wrapper').hide();
            $('.ip_ok, .ip_cancel').hide();
            $('.loader-sc-text, .loader-bg, .loader-sc').show();
            $('.loader-rl-text').hide();
        }
        var update_timer_id = 0;
        var update_timer_max = 0;
        var update_timer_1c = 0;
        var update_timer_i = 0;
        var update__timer_show = false;
        var eventListnerId = -1;

        function showUpdateProgress(fileSize) {
            $('.ip_ok, .ip_cancel').hide();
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
        var show_update_progress_without_t = false;

        function show_update_progress_without(t) {
            show_update_progress_without_t = t;
            if (t) {
                console.log('delete eventListner, progress show without fps, eventerId=' + eventListnerId, new Date());
                deleteEventListner(eventListnerId);
                eventListnerId = -1;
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
        var is_reload_show = false;

        function showReloadProgress() {
            if (is_reload_show) return;
            is_reload_show = true;
            $('.ip_ok, .ip_cancel').hide();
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
                location.href = 'index.html';
            }, 20000);
        }

        function sendBlobUpdate(blob_data, file_name) {
            showUploadProgress();
            var formData = new FormData();
            formData.append('file_upload', blob_data, file_name);
            var event_loaded = 0,
                event_total = 0;
            eventListnerId = setEventListner(function (e) {
                measure = JSON.parse(e.data);
                if (measure.status_code != 'SYS_NOT_STARTED_ERR') {
                    if (measure.burn_progress != undefined && measure.burn_progress < 100) {
                        // console.log('burn=', measure.burn_progress, '    ', new Date());
                        $('.loader-sc-2').width(measure.burn_progress + '%');
                        dog = 0;
                    }
                    if (measure.burn_progress != undefined && measure.burn_progress >= 100) {
                        console.log('burn_finished');
                        showReloadProgress();
                        dog = 0;
                    }
                }
            });
            $('#file_upload_type, #file_upload_method, #file-select, #file_upload').addClass('disabled-active');
            $('#file_upload_type, #file_upload_method, #file-select, #file_upload').prop('disabled', true).attr('disabled', true);
            setTimeout(function () {
                xhr = new XMLHttpRequest();
                xhr.onreadystatechange = state => {
                        // console.log(xhr.status);
                    } // err handling
                xhr.open("POST", url_to_command('upgradeSoftware') + '&upgrade_mode=' + $('#file_upload_method').val(), true);
                xhr.upload.onprogress = function (event) {
                    counter++;
                    dog = 0;
                    event_loaded = event.loaded;
                    event_total = event.total;
                    localStorage['lastLoaded'] = event_loaded;
                    //console.log('Загружено на сервер ' + event.loaded + ' байт из ' + event.total + '=' + (event.loaded * 100 / event.total).toFixed(0) + '%', new Date());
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

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                sendComandToResiver('version', 'get', {}, function (jqXHR) {
                    resiverSettings_ = JSON.parse(jqXHR.responseText);
                    $.extend(true, resiverSettings, resiverSettings_);
                    // console.log(resiverSettings);
                    init_form('system', resiverSettings);
                    model = $('#stb').val().slice(0, 7);
                    console.log("page init  stb:", $('#stb').val().slice(0, 7));
                    if (model == "SR525HD" || model == "SR508HD") {
                        $('#file-select').append('<option value="images/' + model + '_flash_full.bin">' + model + '_flash_full.bin</option>');
                    }
                    $('input, #file-select').on('focusin', function (event) {
                        if (!$(event.target).parent().parent().hasClass('active')) {
                            $('#row_content .wrapper-group').children('.row').removeClass('active');
                            $(event.target).parent().parent().addClass('active');
                        }
                    });
                    $('#file_upload').on('change onchange', function (event) {
                        remove_disabled();
                    });
                    $('#file_upload_type').on('change', function (event) {
                        remove_disabled();
                        if ($(this).val() == 'file_upload') {
                            $('input.form-file-input').trigger('click');
                        }
                        else {}
                        event.preventDefault();
                        return false;
                    });
                    $('#file-select').on('change', function (event) {
                        if ($(this).val() == 'load_file_new') {
                            $('#file_upload_type').val('file_upload');
                            $('option[value="load_file"]').hide();
                            $('#file_upload').val('');
                        }
                        else {
                            $('#file_upload_type').val('ext');
                        }
                        $('#file_upload_type').trigger('change');
                        event.preventDefault();
                        return false;
                    });
                    $('label.form-file-input').on('click touch', function () {
                        if ($(this).hasClass('disabled-default')) return false;
                        $(this).parent().parent().addClass('active');
                        $('select, input:not(.form-file-input)').prop('disabled', true).attr('disabled', true);
                    });
                    $('#file_upload').on('change', function (event) {
                        filename = $('#file_upload')[0].files.length ? $('#file_upload')[0].files[0].name : "";
                        if (filename != '') {
                            $('label.form-file-input').text(filename);
                            $('option[value="load_file"]').text(filename);
                            $('option[value="load_file"]').show();
                            $('#file-select').val('load_file');
                        }
                        else {
                            $('label.form-file-input').text(resolveMLStringId('settings_info_8'));
                            $('option[value="load_file"]').hide();
                            //init_form('system', resiverSettings);
                            model = $('#stb').val().slice(0, 7);
                            console.log("file changed  stb:", $('#stb').val().slice(0, 7));
                            if (model == "SR525HD" || model == "SR508HD") {
                                $('#file-select').val('images/' + model + '_flash_full.bin');
                            }
                            //$('#file-select').val('images/SR525HD_flash_full.bin');
                        }
                        event.preventDefault();
                        return false;
                    });
                    $('input[name="password-to-reset"]').on('focusin', function (event) {
                        $('label.form-file-input').addClass('disabled-default');
                    });
                    $('#file_upload_method').on('focusout change', function (event) {
                        remove_disabled();
                    });
                    $('.ip_ok').on('click touch', function (event) {
                        if ($('#file_upload_type', $(event.target).parent()).length > 0) {
                            $('input, select').addClass('disabled').prop('disabled', true).attr('disabled', true);
                            $('.navbar-toggle').addClass('disabled').attr('disabled', true);
                            if ($('#file_upload_type').val() == 'file_upload') {
                                var file = $("#file_upload")[0].files[0];
                                if (file) {
                                    sendBlobUpdate($("#file_upload")[0].files[0], file.name);
                                }
                            }
                            else {
                                var oReq = new XMLHttpRequest();
                                file = $('#file-select').val();
                                console.log(file);
                                op = $('#file-select option[value="' + file + '"]').text();
                                console.log(op);
                                /*    if (file == "images/flash_full.bin") {
                                        op = op.replace("flash", "508_flash");
                                        file = file.replace("flash", "508_flash");
                                    }  */
                                oReq.open("GET", file, true);
                                oReq.responseType = "blob";
                                oReq.onload = function (oEvent) {
                                    var arrayBuffer = oReq.response; // Note: not oReq.responseText
                                    if (arrayBuffer) {
                                        sendBlobUpdate(arrayBuffer, op);
                                    }
                                };
                                oReq.send(null);
                            }
                        }
                        if ($('#password-to-reset', $(event.target).parent()).length > 0) {
                            /* factoryDefaults */
                            if ($('#password-to-reset', $(event.target).parent()).val() == '0000') {
                                $('#password-to-reset').addClass('disable-active').prop('disabled', true).attr('disabled', true);
                                $('.ip_ok, .ip_cancel').hide();
                                sendComandToResiver('factoryDefaults', 'get', {}, function () {
                                    $('.loader-rl-2 , .loader-rl-2-text, .loader-bg-2').show();
                                    var gl_i = 0;
                                    var int_i = setInterval(function () {
                                        $('.loader-rl-2').width((gl_i * 5) + '%');
                                        gl_i++;
                                        if (gl_i > 19) {
                                            clearInterval(int_i);
                                            //  go_to_connect_page();
                                            location.href = 'index.html';
                                        }
                                    }, 1000);
                                });
                            }
                        }
                        event.preventDefault();
                        return false;
                    });
                    $('.ip_cancel').on('click touch', function (event) {
                        if ($('#password-to-reset', $(event.target).parent()).length > 0) {
                            $('#password-to-reset', $(event.target).parent()).val('');
                            $('label[for="file_upload"]').removeClass('disabled-default');
                        }
                        else {
                            $('#file-select option[value="load_file"]').text(resolveMLStringId('settings_info_8'));
                            $('option[value="load_file"]').prop('selected', true);
                            $('option[value="load_file"]').hide()
                            console.log("cancel  stb:", model);
                            /*   if (model == "SR525HD" || model == "SR508HD") {
                                   $('#file-select').val('images/' + model + '_flash_full.bin');
                               };  */
                            $('#file_upload').val('');
                        }
                        $('.active').removeClass('active');
                        remove_disabled();
                        event.preventDefault();
                        return false;
                    });
                    $('#stb, #web-api, #base_struct').on('click', function (event) {
                        remove_disabled();
                        event.preventDefault();
                        return false;
                    });
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;
    });
})(jQuery);
