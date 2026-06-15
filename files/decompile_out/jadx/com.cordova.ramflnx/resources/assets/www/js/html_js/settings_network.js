//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
}
document.addEventListener('deviceready', onDeviceReady, false);
//------------------------------------------------------------------------
window.network = {
    schema: {
        'wifi-name': {
            type: 'string',
            json_path: 'network.wifi.essid'
        },
        'wifi-password': {
            type: 'string',
            json_path: 'network.wifi.password'
        },
        'stb-name': {
            type: 'string',
            json_path: 'network.auto_connect.stb_name'
        },
        'mobile-name': {
            type: 'string',
            json_path: 'network.auto_connect.essid'
        },
        'mobile-password': {
            type: 'string',
            json_path: 'network.auto_connect.password'
        }
    }
};
(function ($) {
    $(function () {
        //start_event_list();
        var resiverSettings = {};

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                sendComandToResiver('getConfig', 'get', {}, function (jqXHR) {
                    resiverSettings_ = JSON.parse(jqXHR.responseText);
                    $.extend(true, resiverSettings, resiverSettings_);
                    init_form('network', resiverSettings);
                    $('input').on('focusin', function (event) {
                        if (!$('#row_content').hasClass('active')) $('#row_content').addClass('active');
                        remove_disabled();
                    });
                    $('input').on('change onchange', function (event) {
                        remove_disabled();
                    });
                    $('.ip_ok').on('click touch', function (event) {
                        json = form_data_to_submit('network', resiverSettings);
                        $('.ip_ok, .ip_cancel').hide();
                        $('input').addClass('disable-active').prop('disabled', true).attr('disabled', true);
                        sendUpdateConfigComandToResiver(json, function () {
                            $('.loader-rl-2-text').addClass('color-as-loader-rl-2');
                            $('.button-group .mobile-password-wrapper-text').hide();
                            $('.loader-rl-2 , .loader-rl-2-text, .loader-bg-2').show();
                            $('body').removeClass('ip-checked-success');
                            var gl_i = 0;
                            var int_i = setInterval(function () {
                                $('.loader-rl-2').width((gl_i * 5) + '%');
                                gl_i++;
                                if (gl_i > 19) {
                                    clearInterval(int_i);
                                    //   go_to_connect_page();
                                    location.href = 'index.html';
                                }
                            }, 1000);
                        });
                        event.preventDefault();
                        return false;
                    });
                    $('.ip_cancel').on('click touch', function (event) {
                        $('#row_content').removeClass('active');
                        init_form('network', resiverSettings_);
                        event.preventDefault();
                        return false;
                    });
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;
    });
})(jQuery);
