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
        'tv-menu': {
            type: 'string',
            json_path: 'system.language.osd'
        },
        'main-audio-lang': {
            type: 'string',
            json_path: 'system.language.first_audio'
        },
        'second-audio-lang': {
            type: 'string',
            json_path: 'system.language.secondary_audio'
        },
        'subtitles-audio-lang': {
            type: 'string',
            json_path: 'system.language.subtitles'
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
                    init_form('system', resiverSettings);
                    $('select').on('change onchange', function (event) {
                        if (!$(event.target).parent().hasClass('active')) {
                            $(event.target).parent().parent().children().removeClass('active');
                            $(event.target).parent().addClass('active');
                        }
                        json = form_data_to_submit('system', resiverSettings);
                        sendUpdateConfigComandToResiver(json);
                        event.preventDefault();
                        return false;
                    });
                });
            });
        }
        window.setEvent_CFG = setEvent_CFG;
    });
})(jQuery);
