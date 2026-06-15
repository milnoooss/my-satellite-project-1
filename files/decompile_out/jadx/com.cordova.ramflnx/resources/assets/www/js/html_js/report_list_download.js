//------------------------------------------------------------------------
function parent_by_class(element, className_) {
    if (element) {
        if (element.classList.contains(className_)) {
            return element;
        }
        else {
            if (element.parentNode) {
                return parent_by_class(element.parentElement, className_);
            }
        }
    }
    return false;
}

function return_report_wrapper_title(element) {
    return parent_by_class(element, 'report-wrapper-title');
}

function on_click_event(event) {
    element = return_report_wrapper_title(event.target);
    if (element) {
        element = element.parentElement;
        if (element.classList.contains('not-collapse')) return false;
        if (element.classList.contains('disabled-default')) return false;
        if (element.classList.contains('open')) {
            element.classList.remove('open');
        }
        else {
            els = document.getElementsByClassName('report-row-wrapper open');
            if (els.length > 0) {
                for (i = 0; i < els.length; i++) {
                    el = els.item(i);
                    el.classList.remove('open');
                }
            }
            element.classList.add('open');
        }
    }
}

function on_change_filter(event) {
    if (event.target.name == 'checkbox-1' || event.target.name == 'checkbox-2' || event.target.name == 'mult') {
        p1 = parent_by_class(event.target, 'transponders-wrapper');
        p2 = parent_by_class(event.target, 'pe-wrapper');
        p3 = parent_by_class(event.target, 'scale-wrapper');
        if (p1) p = p1;
        if (p2) p = p2;
        if (p3) p = p3;
        if (p) {
            p.classList.remove('show-errors', 'show-with-channels');
            inps = p.querySelectorAll('input');
            if (inps.length > 0) {
                key = 0;
                while (key < inps.length) {
                    el = inps[key];
                    if (el.checked == true) {
                        if (el.name == 'checkbox-1') {
                            p.classList.add('show-with-channels');
                        }
                        else if (el.name == 'checkbox-2') {
                            p.classList.add('show-errors');
                        }
                    }
                    key++;
                }
            };
            if (el.name == 'mult') {
                spec_out(json_data);
            }
        }
    }
}
document.getElementById('report_wrapper').addEventListener('click', on_click_event);
document.getElementById('report_wrapper').addEventListener('touch', on_click_event);
document.getElementById('report_wrapper').addEventListener('change', on_change_filter);
//=============spectrum bands tables=====================================
var cc = '';
var w = (1 - 3 / 100) * document.documentElement.clientWidth; //document.documentElement.clientWidth - 20;
var h = 960; //480;
//---------------------------------------------------------
function spec_out(json_data) {
    cc = document.getElementById("mult");
    if (cc == undefined) return;
    w = (1 - 3 / 100) * document.documentElement.clientWidth; //document.documentElement.clientWidth - 20; //
    if (w >= 800) {
        cc.min = 1;
        if (cc.value > 1) w = 6400 / Math.pow(2, 4 - cc.value);
    }
    else {
        cc.min = 0;
        if (cc.value > 0) w = 6400 / Math.pow(2, 4 - cc.value);
    }
   // console.log(' = ' + cc.value, w);
    h = 960; //480;
    if (cc.value > cc.min) {
        w = 6400 / Math.pow(2, 4 - cc.value);
        s = 12; //step=100mhz
        if (w >= 800) s = 24; //step=50MHz
        if (w == 1600) s = 24; //step=50MHz
        if (w == 3200) s = 60; //step=20MHz
        if (w == 6400) s = 120; //step=10MHz
        //document.getElementById("scale_val").innerHTML = (1200 * (1 - 3 / 100) * window.innerWidth / w).toFixed(0) + 'MHz, Scale: ' + 1200 / s + 'MHz';
        document.getElementById("scale_val").innerHTML = (1200 * (1 - 3 / 100) * document.documentElement.clientWidth / w).toFixed(0) + 'MHz, Scale: ' + 1200 / s + 'MHz';
    }
    else {
        s = 12; //step=100mhz
        if (w >= 800) s = 24; //step=50MHz
        if (w == 1600) s = 48; //step=25MHz
        if (w == 3200) s = 60; //step=20MHz
        if (w == 6400) s = 120; //step=10MHz
        document.getElementById("scale_val").innerHTML = '1200MHz (Full), Scale: 100Mhz';
    }
    var min, max, h1, min2, max2, h2, s, c, n, ctx, ctx_array = [],
        max2_array = [];
    c = document.querySelector('#graph_V');
    c.width = w;
    c.height = h;
    ctx_array[0] = c.getContext('2d');
    c = document.querySelector('#graph_H');
    c.width = w;
    c.height = h;
    ctx_array[1] = c.getContext('2d');
    c = document.querySelector('#graph_V22');
    c.width = w;
    c.height = h;
    ctx_array[2] = c.getContext('2d');
    c = document.querySelector('#graph_H22');
    c.width = w;
    c.height = h;
    ctx_array[3] = c.getContext('2d');
   // console.log('w=', w, 'h=', h);
    data_offset = 0;
    offset = 0;
    spectrum_band_points = json_data.spectrum_band_points;
    for (var n = 0; n < 4; n++) {
        //--------------------------------------------------------
        db = json_data.spectrum_data[n][0];
        min = db;
        max = db;
        for (var i = offset; i < spectrum_band_points; i += (spectrum_band_points / w)) {
            db = json_data.spectrum_data[n][+(i + data_offset).toFixed(0)];
            if (min > db) min = db;
            if (max < db) max = db;
        }
        h1 = +(max - min).toFixed(1);
      //  console.log('min=', min, 'max=', max, 'h1=', h1);
        max2 = 10 + +max.toFixed(0);
        max2_array.push(max2);
        min2 = -10 + +min.toFixed(0);
        h2 = max2 - min2;
      //  console.log('min2=', min2, "max2=", max2, "h2=", h2, 'move=', -(h - max2 * h / 150));
        document.getElementsByTagName('canvas')[n].height = h2 * h / 150;
        //480=full scale
        //---------------------------------------------------------
        ctx = ctx_array[n];
        ctx.setTransform(1, 0, 0, 1, 0, -(h - max2 * h / 150));
        ctx.strokeStyle = "blue";
        ctx.lineWidth = 2;
        ctx.beginPath();
        db = json_data.spectrum_data[n][0];
        ctx.moveTo(0, h - db * h / 150);
       // console.log(json_data.spectrum_band_points / w);
        for (var i = offset; i < spectrum_band_points; i += (spectrum_band_points / w)) {
            db = json_data.spectrum_data[n][+(i + data_offset).toFixed(0)];
            ctx.lineTo(i * (w / spectrum_band_points), h - db * h / 150);
            ctx.moveTo(i * (w / spectrum_band_points), h - db * h / 150);
        }
        ctx.stroke();
        //-------------H grid - 10dB ------------------------
        ctx.beginPath();
        ctx.strokeStyle = "#A0A0A0"; // H grid. s=40, 30MHz step
        ctx.lineWidth = 0.5;
        for (var i = offset; i < spectrum_band_points; i += (w / s)) {
            ctx.moveTo(i, h);
            ctx.lineTo(i, 0);
        }
        ctx.stroke();
        //------------V grid - 5dB -------------------------
        ctx.beginPath();
        ctx.strokeStyle = "#A0A0A0"; // V grid. 5dB step
        ctx.lineWidth = 0.25;
        for (var i = offset, db = 150; i < h; i += (h / 30)) {
            ctx.moveTo(0, i);
            ctx.lineTo(w, i);
        }
        ctx.stroke();
        //-------------V grid - 10dB & scale text-------------
        ctx.beginPath();
        ctx.strokeStyle = "#A0A0A0"; // V grid. 10dB step
        ctx.lineWidth = 0.5;
        for (var i = offset, db = 150; i < h; i += (h / 15), db -= 10) {
            ctx.moveTo(0, i);
            ctx.lineTo(w, i);
            ctx.fillText(db, 10, i - 3);
        }
        ctx.stroke();
        //---------------------------------------------
        //console.log(document.getElementsByTagName('canvas')[n]);
    }
    //document.querySelector('#spec-win').style.opacity = 1;
    //-----------TP background----------------------------------------------
    var i;
    var tone = {
        enabled: 0
    };
    sk = (w / json_data.spectrum_band_points);
    points_per_mhz = json_data.spectrum_band_points / 1200;
    for (i = 0; i < json_data.tp_num; i++) {
        if_idx = dvbs_calc_mid_freq(json_data.common_param[i], json_data.lnb_info, tone) - 950;
        n = (tone.enabled << 1) | (json_data.common_param[i].polarity != 'V');
        ctx = ctx_array[n];
        //console.log("if_idx=" + if_idx);
        //if (json_data.common_param[ i ].polarity == 'V' && tone.enabled == 0)
        {
           // console.log(json_data.common_param[i].freq + " " + if_idx + " " + json_data.common_param[i].polarity + " " + tone.enabled);
            sr = json_data.common_param[i].sr / 1000;
            offset = points_per_mhz * if_idx * sk;
            //console.log(json_data.spectrum_band_points / 1200 + " " + offset + "sr " + sr);
            ctx.fillStyle = 'rgba(0, 0, 200, 0.1)';
            ctx.fillRect(offset - sr / 2 * points_per_mhz * sk, 0, sr * points_per_mhz * sk, h);
            ctx.fillStyle = 'rgba(0, 0, 0, 1)';
            ctx.font = "11px Arial"; //"12px Arial";
            ctx.textAlign = "center";
           // console.log(max2_array[n]);
            if (w >= 1000) ctx.fillText(json_data.common_param[i].freq, offset, 20 + (h - max2_array[n] * h / 150));
        }
    }
    //-------------------------------------------------------------------------------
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
    //------------------------------------------------------------------------------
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
        if (DVBS_LNB_STANDARD == sat.type) {
            if (C_BAND == dvbs_detect_lnb_freq(sat.low_freq)) {
                temp = sat.low_freq - tp.freq;
            }
            else {
                temp = tp.freq - sat.low_freq;
            }
        }
        else if (DVBS_LNB_USER == sat.type) {
            if (0 == tp.polarity) {
                temp = sat.low_freq - tp.freq;
            }
            else if (tp.polarity == 1) {
                temp = sat.high_freq - tp.freq;
            }
        }
        else if (DVBS_LNB_UNIVERSAL == sat.type) {
            k22 = (tp.freq > UNS_LOW_LIMIT) ? 1 : 0;
            tone.enabled = k22;
            if (0 == k22) {
                temp = tp.freq - sat.low_freq;
            }
            else if (1 == k22) {
                temp = tp.freq - sat.high_freq;
            }
        }
        return temp;
    }
}
//----------------------------------------------------------------------------------
