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
        'tv-system': {
            type: 'string',
            json_path: 'system.audio_video.tv_system'
        },
        'tv-resolution': {
            type: 'string',
            json_path: 'system.audio_video.resolution'
        },
        'aspect': {
            type: 'string',
            json_path: 'system.audio_video.aspect'
        },
        'effects': {
            type: 'string',
            json_path: 'system.audio_video.effects'
        },
        'audio_out': {
            type: 'string',
            json_path: 'system.audio_video.audio_out'
        },
        'subtitles': {
            type: 'string',
            json_path: 'system.messages.subtitles'
        },
        'infobaner-time': {
            type: 'int',
            json_path: 'system.messages.infobanner_time'
        },
        'infobaner-transperancy': {
            type: 'int',
            json_path: 'system.messages.infobanner_transperancy'
        },
        'disk-partition': {
            type: 'string',
            json_path: 'mediacenter.record.disk_partition'
        },
        'timeshift': {
            type: 'string',
            json_path: 'mediacenter.record.timeshift'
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
                    // console.log(resiverSettings);
                    init_form('system', resiverSettings);
                    $('input').on('focusin', function (event) {
                        if (!$(event.target).parent().parent().hasClass('active')) {
                            $('#row_content .wrapper-group').children('.row').removeClass('active');
                            $(event.target).parent().parent().addClass('active');
                        }
                    });
                    $('input').on('change onchange', function (event) {});
                    $('select').on('change onchange', function (event) {
                        if ($(this).parents('.row').find('#disk-partition').length > 0) json = form_data_to_submit('mediacenter', resiverSettings, 'system');
                        else json = form_data_to_submit('system', resiverSettings);
                        sendUpdateConfigComandToResiver(json);
                        event.preventDefault();
                        return false;
                    });
                    $('.ip_ok').on('click touch', function (event) {
                        if ($(this).parents('.row').find('#disk-partition').length > 0) json = form_data_to_submit('mediacenter', resiverSettings, 'system');
                        else json = form_data_to_submit('system', resiverSettings);
                        sendUpdateConfigComandToResiver(json);
                        event.preventDefault();
                        return false;
                    });
                    $('.ip_cancel').on('click touch', function (event) {
                        init_form('system', resiverSettings_);
                        event.preventDefault();
                        return false;
                    });
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;
    });
})(jQuery);
