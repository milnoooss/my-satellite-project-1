

function get_blob_bytes_array(start, length, blob) {

  v = new Uint8Array(blob.slice(start, start + length));
  return v;

}

function string_from_bytes(bytes) {
  s = '';
  bytes.forEach(function (el, id) {
    s += String.fromCharCode(el);
  });
  return s;
}

function get_stb_ver_str(bytes) {
  return ('0x' + string_from_bytes(bytes)) / 100;
}

function get_webapi_ver_str(bytes) {
  return ('0x' + string_from_bytes(bytes)) / 100;
}

function set_file_version(bloblfile, returned) {

  offset = 0x40000;
  dmh_indicator = "*^_^*DM(^o^)";

  var reader = new FileReader();

  reader.onloadend = function () {

    var web_api_version_ = {
      status: 'not_init',
      value: '',
      message: ''
    }, stb_version_ = {
      status: 'not_init',
      value: '',
      message: ''
    };

    var v1 = new Uint8Array(reader.result.slice(offset, offset + 12));
    if (dmh_indicator == string_from_bytes(v1)) {

      bin_file = reader.result;

      byte_1 = get_blob_bytes_array(offset + 24 + 1, 1, bin_file);
      byte_2 = get_blob_bytes_array(offset + 24, 1, bin_file)

      block_cnt = (byte_1 << 8) | byte_2;
      //console.log(block_cnt);
      mem_offset = offset + 28;
      //console.log(mem_offset);
      for (i = 0; i < block_cnt; i++) {
        if (get_blob_bytes_array(mem_offset, 1, bin_file)[0] == 0x98) {
          stb_version_.value = get_stb_ver_str(get_blob_bytes_array(mem_offset + 16 + 2, 3, bin_file));
          stb_version_.status = 'init';
          web_api_version_.value = get_webapi_ver_str(get_blob_bytes_array(mem_offset + 16 + 2 + 3, 3, bin_file));
          web_api_version_.status = 'init';
          break;
        }
        mem_offset += 48;
      }

    } else {
      stb_version_.status = 'error';
      stb_version_.message = 'error on checking headers';
      web_api_version_.status = 'error';
      web_api_version_.message = 'error on checking headers';
    }

    returned_data = {};
    returned_data.stb_version_ = stb_version_;
    returned_data.web_api_version_ = web_api_version_;

    returned(returned_data);

  };

  reader.readAsArrayBuffer(bloblfile);

}

function check_file_by_path(file, returned) {
  var oReq = new XMLHttpRequest();
  oReq.open("GET", file, true);
  oReq.responseType = "blob";

  oReq.onload = function (oEvent) {
    var arrayBuffer = oReq.response;
    if (arrayBuffer) {

      set_file_version(arrayBuffer, returned);

    }
  };

  oReq.send(null);
}
