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
        var resiverSettings = {};

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                    resiverSettings_ = JSON.parse(jqXHR.responseText);
                    $.extend(true, resiverSettings, resiverSettings_);
                    // console.log(resiverSettings);
                    if (resiverSettings.system.time.timezone.length == 6) {
                        if (resiverSettings.system.time.timezone[0] == '0') {
                            resiverSettings.system.time.timezone = resiverSettings.system.time.timezone.substr(1);
                        }
                    }
                    init_form('system', resiverSettings);
                    $('select').on('focusin', function (event) {
                        if (!$(event.target).parent().parent().hasClass('active')) {
                            $(event.target).parent().parent().addClass('active');
                        }
                    });
                    $('#gmt').on('change', function (event) {
                        if ($(this).val() == 'false') {
                            $('#timezone, #summertime').prop('disabled', true).addClass('disabled-default');
                        }
                        else {
                            $('#timezone, #summertime').prop('disabled', false).removeClass('disabled-default');
                        }
                    });
                    if ($('#gmt').val() == 'false') {
                        $('#timezone, #summertime').prop('disabled', true).addClass('disabled-default');
                    }
                    else {
                        $('#timezone, #summertime').prop('disabled', false).removeClass('disabled-default');
                    }
                    $('select').on('change onchange', function (event) {
                        json = form_data_to_submit('system', resiverSettings);
                        sendUpdateConfigComandToResiver(json);
                        event.preventDefault();
                        return false;
                    });
                    $('.ip_ok').on('click touch', function (event) {
                        json = form_data_to_submit('system', resiverSettings);
                        sendUpdateConfigComandToResiver(json);
                        remove_disabled();
                        event.preventDefault();
                        return false;
                    });
                    $('.is_cancel').on('click touch', function (event) {
                        init_form('system', resiverSettings_);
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
