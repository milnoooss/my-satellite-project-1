//-----------------------------------------------------------------------
function onDeviceReady() {
    screen.orientation.lock('portrait'); // set to either portrait// start keep awaking
    if (window.plugins && window.plugins.insomnia) {
        window.plugins.insomnia.keepAwake();
    };
}
document.addEventListener('deviceready', onDeviceReady, false);
//------------------------------------------------------------------------
(function ($) {
    $(function () {

        var card_info = undefined;
        var entitle_info = undefined;
        var is_event_start = false;

        function start_my_event_for_n() {
            if (is_event_start) return;
            is_event_start = true;
            setEventListner(function (e) {
                measure = JSON.parse(e.data);
                if (measure.tune_mode == 5) {
                    if (measure.smartcard_info_progress == 0) {
                        card_info = undefined;
                        entitle_info = undefined;
                        $('#card-number').val('');
                        $('#card-version').val('');
                        $('#base_struct').val('');
                        $('.entitle-info').remove();
                    }
                    if (measure.smartcard_info_progress == 1) {
                        if (card_info == undefined) {
                            card_info = measure.smartcard_info;
                            $('#card-number').val(card_info.serial);
                            $('#card-version').val(card_info.version);
                            $('#base_struct').val(card_info.name);
                        }
                    }
                    if (measure.smartcard_info_progress == 2) {
                        if (entitle_info == undefined) {
                            // console.log(measure);
                            card_info = measure.smartcard_info;
                            entitle_info = measure.entitle_info;
                            // console.log(card_info, entitle_info);
                            // sendComandToResiver('commonEvent', 'get', {}, function (jqXHR, textStatus) {
                            $('.entitle-info').remove();
                            // console.log(card_info, entitle_info);
                            $('#card-number').val(card_info.serial);
                            $('#card-version').val(card_info.version);
                            $('#base_struct').val(card_info.name);
                            entitle_info.forEach(function (el, id) {
                                // console.log(el, id);
                                $('.card-info-groups').append('<div class="entitle-info">' + '<div class="entitle-info-wrapper-1"><div class="entitle-info-title-1" data-mlr-text="card_info_5">' + resolveMLStringId('card_info_5') + '</div><div class="entitle-info-value-1"><span>' + el.start_time + '</span>-<span>' + el.end_time + '</span></div></div>' + '<div class="entitle-info-wrapper-2"><div class="entitle-info-title-2" data-mlr-text="card_info_6">' + resolveMLStringId('card_info_6') + '</div><div class="entitle-info-value-2"><span>' + el.class + '</span> <span>' + el.id + '</span></div></div>' + '<div class="entitle-info-wrapper-3"><div class="entitle-info-title-3" data-mlr-text="card_info_7">' + resolveMLStringId('card_info_7') + '</div><div class="entitle-info-value-3">' + el.name + '</div></div>' + '</div>');
                            });
                            // });
                        }
                    }
                }
            });
        }
        start_my_event_for_n();

        function setEvent_CFG() {
            var evt_set = sendComandToResiver('commonEvent', 'get', {}, function (jqXHR) {
                // console.log("cfg, groupes");
                sendComandToResiver('smartcardInfo', 'get', {}, function (jqXHR) {
                    // resiverSettings_ = JSON.parse(jqXHR.responseText);
                    // // console.log(resiverSettings_);
                    // $.extend(true, resiverSettings, resiverSettings_);
                    //
                    // console.log(resiverSettings);
                });
            })
        }
        window.setEvent_CFG = setEvent_CFG;
        // $(document).on('card-not-detected', go_to_connect_page);
    });
})(jQuery);
