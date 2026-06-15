package com.github.kevinsawicki.http;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.AccessController;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes8.dex */
public class HttpRequest {
    private static final String BOUNDARY = "00content0boundary00";
    public static final String CHARSET_UTF8 = "UTF-8";
    public static final String CONTENT_TYPE_FORM = "application/x-www-form-urlencoded";
    public static final String CONTENT_TYPE_JSON = "application/json";
    private static final String CONTENT_TYPE_MULTIPART = "multipart/form-data; boundary=00content0boundary00";
    private static final String CRLF = "\r\n";
    public static final String ENCODING_GZIP = "gzip";
    public static final String HEADER_ACCEPT = "Accept";
    public static final String HEADER_ACCEPT_CHARSET = "Accept-Charset";
    public static final String HEADER_ACCEPT_ENCODING = "Accept-Encoding";
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String HEADER_CACHE_CONTROL = "Cache-Control";
    public static final String HEADER_CONTENT_ENCODING = "Content-Encoding";
    public static final String HEADER_CONTENT_LENGTH = "Content-Length";
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_DATE = "Date";
    public static final String HEADER_ETAG = "ETag";
    public static final String HEADER_EXPIRES = "Expires";
    public static final String HEADER_IF_NONE_MATCH = "If-None-Match";
    public static final String HEADER_LAST_MODIFIED = "Last-Modified";
    public static final String HEADER_LOCATION = "Location";
    public static final String HEADER_PROXY_AUTHORIZATION = "Proxy-Authorization";
    public static final String HEADER_REFERER = "Referer";
    public static final String HEADER_SERVER = "Server";
    public static final String HEADER_USER_AGENT = "User-Agent";
    public static final String METHOD_DELETE = "DELETE";
    public static final String METHOD_GET = "GET";
    public static final String METHOD_HEAD = "HEAD";
    public static final String METHOD_OPTIONS = "OPTIONS";
    public static final String METHOD_POST = "POST";
    public static final String METHOD_PUT = "PUT";
    public static final String METHOD_TRACE = "TRACE";
    public static final String PARAM_CHARSET = "charset";
    private static ArrayList PINNED_CERTS;
    private static SSLSocketFactory PINNED_FACTORY;
    private static SSLSocketFactory TRUSTED_FACTORY;
    private static HostnameVerifier TRUSTED_VERIFIER;
    private boolean form;
    private String httpProxyHost;
    private int httpProxyPort;
    private boolean multipart;
    private RequestOutputStream output;
    private final String requestMethod;
    private final URL url;
    private static final String[] EMPTY_STRINGS = new String[0];
    private static ConnectionFactory CONNECTION_FACTORY = ConnectionFactory.DEFAULT;
    private HttpURLConnection connection = null;
    private boolean ignoreCloseExceptions = true;
    private boolean uncompress = false;
    private int bufferSize = 8192;
    private long totalSize = -1;
    private long totalWritten = 0;
    private UploadProgress progress = UploadProgress.DEFAULT;

    static /* bridge */ /* synthetic */ int -$$Nest$fgetbufferSize(HttpRequest httpRequest) {
        return httpRequest.bufferSize;
    }

    static /* bridge */ /* synthetic */ UploadProgress -$$Nest$fgetprogress(HttpRequest httpRequest) {
        return httpRequest.progress;
    }

    static /* bridge */ /* synthetic */ long -$$Nest$fgettotalSize(HttpRequest httpRequest) {
        return httpRequest.totalSize;
    }

    static /* bridge */ /* synthetic */ long -$$Nest$fgettotalWritten(HttpRequest httpRequest) {
        return httpRequest.totalWritten;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$fputtotalWritten(HttpRequest httpRequest, long j) {
        httpRequest.totalWritten = j;
    }

    static /* bridge */ /* synthetic */ String -$$Nest$smgetValidCharset(String str) {
        return getValidCharset(str);
    }

    private static String getValidCharset(String charset) {
        if (charset != null && charset.length() > 0) {
            return charset;
        }
        return "UTF-8";
    }

    private static SSLSocketFactory getPinnedFactory() throws HttpRequestException {
        if (PINNED_FACTORY != null) {
            return PINNED_FACTORY;
        }
        IOException e = new IOException("You must add at least 1 certificate in order to pin to certificates");
        throw new HttpRequestException(e);
    }

    class 1 implements X509TrustManager {
        1() {
        }

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        public void checkClientTrusted(X509Certificate[] chain, String authType) {
        }

        public void checkServerTrusted(X509Certificate[] chain, String authType) {
        }
    }

    private static SSLSocketFactory getTrustedFactory() throws HttpRequestException {
        if (TRUSTED_FACTORY == null) {
            TrustManager[] trustAllCerts = {new 1()};
            try {
                SSLContext context = SSLContext.getInstance("TLS");
                context.init((KeyManager[]) null, trustAllCerts, new SecureRandom());
                TRUSTED_FACTORY = context.getSocketFactory();
            } catch (GeneralSecurityException e) {
                IOException ioException = new IOException("Security exception configuring SSL context");
                ioException.initCause(e);
                throw new HttpRequestException(ioException);
            }
        }
        return TRUSTED_FACTORY;
    }

    class 2 implements HostnameVerifier {
        2() {
        }

        public boolean verify(String hostname, SSLSession session) {
            return true;
        }
    }

    private static HostnameVerifier getTrustedVerifier() {
        if (TRUSTED_VERIFIER == null) {
            TRUSTED_VERIFIER = new 2();
        }
        return TRUSTED_VERIFIER;
    }

    private static StringBuilder addPathSeparator(String baseUrl, StringBuilder result) {
        if (baseUrl.indexOf(58) + 2 == baseUrl.lastIndexOf(47)) {
            result.append('/');
        }
        return result;
    }

    private static StringBuilder addParamPrefix(String baseUrl, StringBuilder result) {
        int queryStart = baseUrl.indexOf(63);
        int lastChar = result.length() - 1;
        if (queryStart == -1) {
            result.append('?');
        } else if (queryStart < lastChar && baseUrl.charAt(lastChar) != '&') {
            result.append('&');
        }
        return result;
    }

    private static StringBuilder addParam(Object key, Object value, StringBuilder result) {
        if (value != null && value.getClass().isArray()) {
            value = arrayToList(value);
        }
        if (value instanceof Iterable) {
            Iterator<?> iterator = ((Iterable) value).iterator();
            while (iterator.hasNext()) {
                result.append(key);
                result.append("[]=");
                Object element = iterator.next();
                if (element != null) {
                    result.append(element);
                }
                if (iterator.hasNext()) {
                    result.append("&");
                }
            }
        } else {
            result.append(key);
            result.append("=");
            if (value != null) {
                result.append(value);
            }
        }
        return result;
    }

    public interface ConnectionFactory {
        public static final ConnectionFactory DEFAULT = new 1();

        HttpURLConnection create(URL url) throws IOException;

        HttpURLConnection create(URL url, Proxy proxy) throws IOException;

        class 1 implements ConnectionFactory {
            1() {
            }

            public HttpURLConnection create(URL url) throws IOException {
                return url.openConnection();
            }

            public HttpURLConnection create(URL url, Proxy proxy) throws IOException {
                return url.openConnection(proxy);
            }
        }
    }

    public static void setConnectionFactory(ConnectionFactory connectionFactory) {
        if (connectionFactory == null) {
            CONNECTION_FACTORY = ConnectionFactory.DEFAULT;
        } else {
            CONNECTION_FACTORY = connectionFactory;
        }
    }

    public static void addCert(Certificate ca) throws GeneralSecurityException, IOException {
        if (PINNED_CERTS == null) {
            PINNED_CERTS = new ArrayList();
        }
        PINNED_CERTS.add(ca);
        String keyStoreType = KeyStore.getDefaultType();
        KeyStore keyStore = KeyStore.getInstance(keyStoreType);
        keyStore.load((InputStream) null, (char[]) null);
        for (int i = 0; i < PINNED_CERTS.size(); i++) {
            keyStore.setCertificateEntry("CA" + i, (Certificate) PINNED_CERTS.get(i));
        }
        String tmfAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(tmfAlgorithm);
        tmf.init(keyStore);
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init((KeyManager[]) null, tmf.getTrustManagers(), (SecureRandom) null);
        PINNED_FACTORY = sslContext.getSocketFactory();
    }

    public static void addCert(InputStream in) throws GeneralSecurityException, IOException {
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        try {
            Certificate ca = cf.generateCertificate(in);
            addCert(ca);
        } finally {
            in.close();
        }
    }

    public interface UploadProgress {
        public static final UploadProgress DEFAULT = new 1();

        void onUpload(long j, long j2);

        class 1 implements UploadProgress {
            1() {
            }

            public void onUpload(long uploaded, long total) {
            }
        }
    }

    public static class Base64 {
        private static final byte EQUALS_SIGN = 61;
        private static final String PREFERRED_ENCODING = "US-ASCII";
        private static final byte[] _STANDARD_ALPHABET = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        private Base64() {
        }

        private static byte[] encode3to4(byte[] source, int srcOffset, int numSigBytes, byte[] destination, int destOffset) {
            byte[] ALPHABET = _STANDARD_ALPHABET;
            int inBuff = (numSigBytes > 2 ? (source[srcOffset + 2] << 24) >>> 24 : 0) | (numSigBytes > 0 ? (source[srcOffset] << 24) >>> 8 : 0) | (numSigBytes > 1 ? (source[srcOffset + 1] << 24) >>> 16 : 0);
            switch (numSigBytes) {
                case 1:
                    destination[destOffset] = ALPHABET[inBuff >>> 18];
                    destination[destOffset + 1] = ALPHABET[(inBuff >>> 12) & 63];
                    destination[destOffset + 2] = 61;
                    destination[destOffset + 3] = 61;
                    break;
                case 2:
                    destination[destOffset] = ALPHABET[inBuff >>> 18];
                    destination[destOffset + 1] = ALPHABET[(inBuff >>> 12) & 63];
                    destination[destOffset + 2] = ALPHABET[(inBuff >>> 6) & 63];
                    destination[destOffset + 3] = 61;
                    break;
                case 3:
                    destination[destOffset] = ALPHABET[inBuff >>> 18];
                    destination[destOffset + 1] = ALPHABET[(inBuff >>> 12) & 63];
                    destination[destOffset + 2] = ALPHABET[(inBuff >>> 6) & 63];
                    destination[destOffset + 3] = ALPHABET[inBuff & 63];
                    break;
            }
            return destination;
        }

        public static String encode(String string) {
            byte[] bytes;
            try {
                bytes = string.getBytes("US-ASCII");
            } catch (UnsupportedEncodingException e) {
                bytes = string.getBytes();
            }
            return encodeBytes(bytes);
        }

        public static String encodeBytes(byte[] source) {
            return encodeBytes(source, 0, source.length);
        }

        public static String encodeBytes(byte[] source, int off, int len) {
            byte[] encoded = encodeBytesToBytes(source, off, len);
            try {
                return new String(encoded, "US-ASCII");
            } catch (UnsupportedEncodingException e) {
                return new String(encoded);
            }
        }

        public static byte[] encodeBytesToBytes(byte[] source, int off, int len) {
            if (source == null) {
                throw new NullPointerException("Cannot serialize a null array.");
            }
            if (off < 0) {
                throw new IllegalArgumentException("Cannot have negative offset: " + off);
            }
            if (len < 0) {
                throw new IllegalArgumentException("Cannot have length offset: " + len);
            }
            if (off + len > source.length) {
                throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", new Object[]{Integer.valueOf(off), Integer.valueOf(len), Integer.valueOf(source.length)}));
            }
            int encLen = ((len / 3) * 4) + (len % 3 <= 0 ? 0 : 4);
            byte[] outBuff = new byte[encLen];
            int d = 0;
            int e = 0;
            int len2 = len - 2;
            while (d < len2) {
                encode3to4(source, d + off, 3, outBuff, e);
                d += 3;
                e += 4;
            }
            if (d < len) {
                encode3to4(source, d + off, len - d, outBuff, e);
                e += 4;
            }
            if (e <= outBuff.length - 1) {
                byte[] finalOut = new byte[e];
                System.arraycopy(outBuff, 0, finalOut, 0, e);
                return finalOut;
            }
            return outBuff;
        }
    }

    public static class HttpRequestException extends RuntimeException {
        private static final long serialVersionUID = -1170466989781746231L;

        public HttpRequestException(IOException cause) {
            super(cause);
        }

        public IOException getCause() {
            return super.getCause();
        }
    }

    protected static abstract class Operation implements Callable {
        protected abstract void done() throws IOException;

        protected abstract Object run() throws HttpRequestException, IOException;

        protected Operation() {
        }

        public Object call() throws HttpRequestException {
            try {
                try {
                    try {
                        Object run = run();
                        try {
                            done();
                        } catch (IOException e) {
                            if (0 == 0) {
                                throw new HttpRequestException(e);
                            }
                        }
                        return run;
                    } catch (Throwable th) {
                        try {
                            done();
                        } catch (IOException e2) {
                            if (0 == 0) {
                                throw new HttpRequestException(e2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    throw new HttpRequestException(e3);
                }
            } catch (HttpRequestException e4) {
                throw e4;
            }
        }
    }

    protected static abstract class CloseOperation extends Operation {
        private final Closeable closeable;
        private final boolean ignoreCloseExceptions;

        protected CloseOperation(Closeable closeable, boolean ignoreCloseExceptions) {
            this.closeable = closeable;
            this.ignoreCloseExceptions = ignoreCloseExceptions;
        }

        protected void done() throws IOException {
            if (this.closeable instanceof Flushable) {
                this.closeable.flush();
            }
            if (this.ignoreCloseExceptions) {
                try {
                    this.closeable.close();
                } catch (IOException e) {
                }
            } else {
                this.closeable.close();
            }
        }
    }

    protected static abstract class FlushOperation extends Operation {
        private final Flushable flushable;

        protected FlushOperation(Flushable flushable) {
            this.flushable = flushable;
        }

        protected void done() throws IOException {
            this.flushable.flush();
        }
    }

    public static class RequestOutputStream extends BufferedOutputStream {
        private final CharsetEncoder encoder;

        static /* bridge */ /* synthetic */ CharsetEncoder -$$Nest$fgetencoder(RequestOutputStream requestOutputStream) {
            return requestOutputStream.encoder;
        }

        public RequestOutputStream(OutputStream stream, String charset, int bufferSize) {
            super(stream, bufferSize);
            this.encoder = Charset.forName(HttpRequest.-$$Nest$smgetValidCharset(charset)).newEncoder();
        }

        public RequestOutputStream write(String value) throws IOException {
            ByteBuffer bytes = this.encoder.encode(CharBuffer.wrap(value));
            super.write(bytes.array(), 0, bytes.limit());
            return this;
        }
    }

    private static List arrayToList(Object array) {
        if (array instanceof Object[]) {
            return Arrays.asList((Object[]) array);
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (array instanceof int[]) {
            int[] iArr = (int[]) array;
            int length = iArr.length;
            while (i < length) {
                int value = iArr[i];
                arrayList.add(Integer.valueOf(value));
                i++;
            }
        } else if (array instanceof boolean[]) {
            boolean[] zArr = (boolean[]) array;
            int length2 = zArr.length;
            while (i < length2) {
                boolean value2 = zArr[i];
                arrayList.add(Boolean.valueOf(value2));
                i++;
            }
        } else if (array instanceof long[]) {
            long[] jArr = (long[]) array;
            int length3 = jArr.length;
            while (i < length3) {
                long value3 = jArr[i];
                arrayList.add(Long.valueOf(value3));
                i++;
            }
        } else if (array instanceof float[]) {
            float[] fArr = (float[]) array;
            int length4 = fArr.length;
            while (i < length4) {
                float value4 = fArr[i];
                arrayList.add(Float.valueOf(value4));
                i++;
            }
        } else if (array instanceof double[]) {
            double[] dArr = (double[]) array;
            int length5 = dArr.length;
            while (i < length5) {
                double value5 = dArr[i];
                arrayList.add(Double.valueOf(value5));
                i++;
            }
        } else if (array instanceof short[]) {
            short[] sArr = (short[]) array;
            int length6 = sArr.length;
            while (i < length6) {
                short value6 = sArr[i];
                arrayList.add(Short.valueOf(value6));
                i++;
            }
        } else if (array instanceof byte[]) {
            byte[] bArr = (byte[]) array;
            int length7 = bArr.length;
            while (i < length7) {
                byte value7 = bArr[i];
                arrayList.add(Byte.valueOf(value7));
                i++;
            }
        } else if (array instanceof char[]) {
            char[] cArr = (char[]) array;
            int length8 = cArr.length;
            while (i < length8) {
                char value8 = cArr[i];
                arrayList.add(Character.valueOf(value8));
                i++;
            }
        }
        return arrayList;
    }

    public static String encode(CharSequence url) throws HttpRequestException {
        try {
            URL parsed = new URL(url.toString());
            String host = parsed.getHost();
            int port = parsed.getPort();
            if (port != -1) {
                host = host + ':' + Integer.toString(port);
            }
            try {
                String encoded = new URI(parsed.getProtocol(), host, parsed.getPath(), parsed.getQuery(), (String) null).toASCIIString();
                int paramsStart = encoded.indexOf(63);
                if (paramsStart > 0 && paramsStart + 1 < encoded.length()) {
                    return encoded.substring(0, paramsStart + 1) + encoded.substring(paramsStart + 1).replace("+", "%2B");
                }
                return encoded;
            } catch (URISyntaxException e) {
                IOException io = new IOException("Parsing URI failed");
                io.initCause(e);
                throw new HttpRequestException(io);
            }
        } catch (IOException e2) {
            throw new HttpRequestException(e2);
        }
    }

    public static String append(CharSequence url, Map map) {
        String baseUrl = url.toString();
        if (map == null || map.isEmpty()) {
            return baseUrl;
        }
        StringBuilder result = new StringBuilder(baseUrl);
        addPathSeparator(baseUrl, result);
        addParamPrefix(baseUrl, result);
        Iterator<?> iterator = map.entrySet().iterator();
        Map.Entry<?, ?> entry = (Map.Entry) iterator.next();
        addParam(entry.getKey().toString(), entry.getValue(), result);
        while (iterator.hasNext()) {
            result.append('&');
            Map.Entry<?, ?> entry2 = (Map.Entry) iterator.next();
            addParam(entry2.getKey().toString(), entry2.getValue(), result);
        }
        return result.toString();
    }

    public static String append(CharSequence url, Object... params) {
        String baseUrl = url.toString();
        if (params == null || params.length == 0) {
            return baseUrl;
        }
        if (params.length % 2 != 0) {
            throw new IllegalArgumentException("Must specify an even number of parameter names/values");
        }
        StringBuilder result = new StringBuilder(baseUrl);
        addPathSeparator(baseUrl, result);
        addParamPrefix(baseUrl, result);
        addParam(params[0], params[1], result);
        for (int i = 2; i < params.length; i += 2) {
            result.append('&');
            addParam(params[i], params[i + 1], result);
        }
        return result.toString();
    }

    public static HttpRequest get(CharSequence url) throws HttpRequestException {
        return new HttpRequest(url, "GET");
    }

    public static HttpRequest get(URL url) throws HttpRequestException {
        return new HttpRequest(url, "GET");
    }

    public static HttpRequest get(CharSequence baseUrl, Map map, boolean encode) {
        String url = append(baseUrl, map);
        return get((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest get(CharSequence baseUrl, boolean encode, Object... params) {
        String url = append(baseUrl, params);
        return get((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest post(CharSequence url) throws HttpRequestException {
        return new HttpRequest(url, "POST");
    }

    public static HttpRequest post(URL url) throws HttpRequestException {
        return new HttpRequest(url, "POST");
    }

    public static HttpRequest post(CharSequence baseUrl, Map map, boolean encode) {
        String url = append(baseUrl, map);
        return post((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest post(CharSequence baseUrl, boolean encode, Object... params) {
        String url = append(baseUrl, params);
        return post((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest put(CharSequence url) throws HttpRequestException {
        return new HttpRequest(url, "PUT");
    }

    public static HttpRequest put(URL url) throws HttpRequestException {
        return new HttpRequest(url, "PUT");
    }

    public static HttpRequest put(CharSequence baseUrl, Map map, boolean encode) {
        String url = append(baseUrl, map);
        return put((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest put(CharSequence baseUrl, boolean encode, Object... params) {
        String url = append(baseUrl, params);
        return put((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest delete(CharSequence url) throws HttpRequestException {
        return new HttpRequest(url, "DELETE");
    }

    public static HttpRequest delete(URL url) throws HttpRequestException {
        return new HttpRequest(url, "DELETE");
    }

    public static HttpRequest delete(CharSequence baseUrl, Map map, boolean encode) {
        String url = append(baseUrl, map);
        return delete((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest delete(CharSequence baseUrl, boolean encode, Object... params) {
        String url = append(baseUrl, params);
        return delete((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest head(CharSequence url) throws HttpRequestException {
        return new HttpRequest(url, "HEAD");
    }

    public static HttpRequest head(URL url) throws HttpRequestException {
        return new HttpRequest(url, "HEAD");
    }

    public static HttpRequest head(CharSequence baseUrl, Map map, boolean encode) {
        String url = append(baseUrl, map);
        return head((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest head(CharSequence baseUrl, boolean encode, Object... params) {
        String url = append(baseUrl, params);
        return head((CharSequence) (encode ? encode(url) : url));
    }

    public static HttpRequest options(CharSequence url) throws HttpRequestException {
        return new HttpRequest(url, "OPTIONS");
    }

    public static HttpRequest options(URL url) throws HttpRequestException {
        return new HttpRequest(url, "OPTIONS");
    }

    public static HttpRequest trace(CharSequence url) throws HttpRequestException {
        return new HttpRequest(url, "TRACE");
    }

    public static HttpRequest trace(URL url) throws HttpRequestException {
        return new HttpRequest(url, "TRACE");
    }

    public static void keepAlive(boolean keepAlive) {
        setProperty("http.keepAlive", Boolean.toString(keepAlive));
    }

    public static void maxConnections(int maxConnections) {
        setProperty("http.maxConnections", Integer.toString(maxConnections));
    }

    public static void proxyHost(String host) {
        setProperty("http.proxyHost", host);
        setProperty("https.proxyHost", host);
    }

    public static void proxyPort(int port) {
        String portValue = Integer.toString(port);
        setProperty("http.proxyPort", portValue);
        setProperty("https.proxyPort", portValue);
    }

    public static void nonProxyHosts(String... hosts) {
        if (hosts == null || hosts.length <= 0) {
            setProperty("http.nonProxyHosts", null);
            return;
        }
        StringBuilder separated = new StringBuilder();
        int last = hosts.length - 1;
        for (int i = 0; i < last; i++) {
            separated.append(hosts[i]).append('|');
        }
        separated.append(hosts[last]);
        setProperty("http.nonProxyHosts", separated.toString());
    }

    class 3 implements PrivilegedAction {
        final /* synthetic */ String val$name;
        final /* synthetic */ String val$value;

        3(String str, String str2) {
            this.val$name = str;
            this.val$value = str2;
        }

        public String run() {
            return System.setProperty(this.val$name, this.val$value);
        }
    }

    private static String setProperty(String name, String value) {
        PrivilegedAction<String> action;
        if (value != null) {
            action = new 3(name, value);
        } else {
            action = new 4(name);
        }
        return (String) AccessController.doPrivileged(action);
    }

    class 4 implements PrivilegedAction {
        final /* synthetic */ String val$name;

        4(String str) {
            this.val$name = str;
        }

        public String run() {
            return System.clearProperty(this.val$name);
        }
    }

    public HttpRequest(CharSequence url, String method) throws HttpRequestException {
        try {
            this.url = new URL(url.toString());
            this.requestMethod = method;
        } catch (MalformedURLException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest(URL url, String method) throws HttpRequestException {
        this.url = url;
        this.requestMethod = method;
    }

    private Proxy createProxy() {
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.httpProxyHost, this.httpProxyPort));
    }

    private HttpURLConnection createConnection() {
        HttpURLConnection connection;
        try {
            if (this.httpProxyHost != null) {
                connection = CONNECTION_FACTORY.create(this.url, createProxy());
            } else {
                connection = CONNECTION_FACTORY.create(this.url);
            }
            connection.setRequestMethod(this.requestMethod);
            return connection;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public String toString() {
        return method() + ' ' + url();
    }

    public HttpURLConnection getConnection() {
        if (this.connection == null) {
            this.connection = createConnection();
        }
        return this.connection;
    }

    public HttpRequest ignoreCloseExceptions(boolean ignore) {
        this.ignoreCloseExceptions = ignore;
        return this;
    }

    public boolean ignoreCloseExceptions() {
        return this.ignoreCloseExceptions;
    }

    public int code() throws HttpRequestException {
        try {
            closeOutput();
            return getConnection().getResponseCode();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest code(AtomicInteger output) throws HttpRequestException {
        output.set(code());
        return this;
    }

    public boolean ok() throws HttpRequestException {
        return 200 == code();
    }

    public boolean created() throws HttpRequestException {
        return 201 == code();
    }

    public boolean noContent() throws HttpRequestException {
        return 204 == code();
    }

    public boolean serverError() throws HttpRequestException {
        return 500 == code();
    }

    public boolean badRequest() throws HttpRequestException {
        return 400 == code();
    }

    public boolean notFound() throws HttpRequestException {
        return 404 == code();
    }

    public boolean notModified() throws HttpRequestException {
        return 304 == code();
    }

    public String message() throws HttpRequestException {
        try {
            closeOutput();
            return getConnection().getResponseMessage();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest disconnect() {
        getConnection().disconnect();
        return this;
    }

    public HttpRequest chunk(int size) {
        getConnection().setChunkedStreamingMode(size);
        return this;
    }

    public HttpRequest bufferSize(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("Size must be greater than zero");
        }
        this.bufferSize = size;
        return this;
    }

    public int bufferSize() {
        return this.bufferSize;
    }

    public HttpRequest uncompress(boolean uncompress) {
        this.uncompress = uncompress;
        return this;
    }

    protected ByteArrayOutputStream byteStream() {
        int size = contentLength();
        if (size > 0) {
            return new ByteArrayOutputStream(size);
        }
        return new ByteArrayOutputStream();
    }

    public String body(String charset) throws HttpRequestException {
        ByteArrayOutputStream output = byteStream();
        try {
            copy((InputStream) buffer(), (OutputStream) output);
            return output.toString(getValidCharset(charset));
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public String body() throws HttpRequestException {
        return body(charset());
    }

    public HttpRequest body(AtomicReference atomicReference) throws HttpRequestException {
        atomicReference.set(body());
        return this;
    }

    public HttpRequest body(AtomicReference atomicReference, String charset) throws HttpRequestException {
        atomicReference.set(body(charset));
        return this;
    }

    public boolean isBodyEmpty() throws HttpRequestException {
        return contentLength() == 0;
    }

    public byte[] bytes() throws HttpRequestException {
        ByteArrayOutputStream output = byteStream();
        try {
            copy((InputStream) buffer(), (OutputStream) output);
            return output.toByteArray();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public BufferedInputStream buffer() throws HttpRequestException {
        return new BufferedInputStream(stream(), this.bufferSize);
    }

    public InputStream stream() throws HttpRequestException {
        InputStream stream;
        if (code() < 400) {
            try {
                stream = getConnection().getInputStream();
            } catch (IOException e) {
                throw new HttpRequestException(e);
            }
        } else {
            stream = getConnection().getErrorStream();
            if (stream == null) {
                try {
                    stream = getConnection().getInputStream();
                } catch (IOException e2) {
                    if (contentLength() > 0) {
                        throw new HttpRequestException(e2);
                    }
                    stream = new ByteArrayInputStream(new byte[0]);
                }
            }
        }
        if (!this.uncompress || !"gzip".equals(contentEncoding())) {
            return stream;
        }
        try {
            return new GZIPInputStream(stream);
        } catch (IOException e3) {
            throw new HttpRequestException(e3);
        }
    }

    public InputStreamReader reader(String charset) throws HttpRequestException {
        try {
            return new InputStreamReader(stream(), getValidCharset(charset));
        } catch (UnsupportedEncodingException e) {
            throw new HttpRequestException(e);
        }
    }

    public InputStreamReader reader() throws HttpRequestException {
        return reader(charset());
    }

    public BufferedReader bufferedReader(String charset) throws HttpRequestException {
        return new BufferedReader(reader(charset), this.bufferSize);
    }

    public BufferedReader bufferedReader() throws HttpRequestException {
        return bufferedReader(charset());
    }

    public HttpRequest receive(File file) throws HttpRequestException {
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), this.bufferSize);
            return (HttpRequest) new 5(bufferedOutputStream, this.ignoreCloseExceptions, bufferedOutputStream).call();
        } catch (FileNotFoundException e) {
            throw new HttpRequestException(e);
        }
    }

    class 5 extends CloseOperation {
        final /* synthetic */ OutputStream val$output;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        5(Closeable closeable, boolean ignoreCloseExceptions, OutputStream outputStream) {
            super(closeable, ignoreCloseExceptions);
            this.val$output = outputStream;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public HttpRequest run() throws HttpRequestException, IOException {
            return HttpRequest.this.receive(this.val$output);
        }
    }

    public HttpRequest receive(OutputStream output) throws HttpRequestException {
        try {
            return copy((InputStream) buffer(), output);
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest receive(PrintStream output) throws HttpRequestException {
        return receive((OutputStream) output);
    }

    class 6 extends CloseOperation {
        final /* synthetic */ Appendable val$appendable;
        final /* synthetic */ BufferedReader val$reader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        6(Closeable closeable, boolean ignoreCloseExceptions, BufferedReader bufferedReader, Appendable appendable) {
            super(closeable, ignoreCloseExceptions);
            this.val$reader = bufferedReader;
            this.val$appendable = appendable;
        }

        public HttpRequest run() throws IOException {
            CharBuffer buffer = CharBuffer.allocate(HttpRequest.-$$Nest$fgetbufferSize(HttpRequest.this));
            while (true) {
                int read = this.val$reader.read(buffer);
                if (read != -1) {
                    buffer.rewind();
                    this.val$appendable.append(buffer, 0, read);
                    buffer.rewind();
                } else {
                    return HttpRequest.this;
                }
            }
        }
    }

    public HttpRequest receive(Appendable appendable) throws HttpRequestException {
        BufferedReader reader = bufferedReader();
        return (HttpRequest) new 6(reader, this.ignoreCloseExceptions, reader, appendable).call();
    }

    class 7 extends CloseOperation {
        final /* synthetic */ BufferedReader val$reader;
        final /* synthetic */ Writer val$writer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        7(Closeable closeable, boolean ignoreCloseExceptions, BufferedReader bufferedReader, Writer writer) {
            super(closeable, ignoreCloseExceptions);
            this.val$reader = bufferedReader;
            this.val$writer = writer;
        }

        public HttpRequest run() throws IOException {
            return HttpRequest.this.copy((Reader) this.val$reader, this.val$writer);
        }
    }

    public HttpRequest receive(Writer writer) throws HttpRequestException {
        BufferedReader reader = bufferedReader();
        return (HttpRequest) new 7(reader, this.ignoreCloseExceptions, reader, writer).call();
    }

    public HttpRequest readTimeout(int timeout) {
        getConnection().setReadTimeout(timeout);
        return this;
    }

    public HttpRequest connectTimeout(int timeout) {
        getConnection().setConnectTimeout(timeout);
        return this;
    }

    public HttpRequest header(String name, String value) {
        getConnection().setRequestProperty(name, value);
        return this;
    }

    public HttpRequest header(String name, Number value) {
        return header(name, value != null ? value.toString() : null);
    }

    public HttpRequest headers(Map map) {
        if (!map.isEmpty()) {
            for (Map.Entry<String, String> header : map.entrySet()) {
                header(header);
            }
        }
        return this;
    }

    public HttpRequest header(Map.Entry entry) {
        return header((String) entry.getKey(), (String) entry.getValue());
    }

    public String header(String name) throws HttpRequestException {
        closeOutputQuietly();
        return getConnection().getHeaderField(name);
    }

    public Map headers() throws HttpRequestException {
        closeOutputQuietly();
        return getConnection().getHeaderFields();
    }

    public long dateHeader(String name) throws HttpRequestException {
        return dateHeader(name, -1L);
    }

    public long dateHeader(String name, long defaultValue) throws HttpRequestException {
        closeOutputQuietly();
        return getConnection().getHeaderFieldDate(name, defaultValue);
    }

    public int intHeader(String name) throws HttpRequestException {
        return intHeader(name, -1);
    }

    public int intHeader(String name, int defaultValue) throws HttpRequestException {
        closeOutputQuietly();
        return getConnection().getHeaderFieldInt(name, defaultValue);
    }

    public String[] headers(String name) {
        Map<String, List<String>> headers = headers();
        if (headers == null || headers.isEmpty()) {
            return EMPTY_STRINGS;
        }
        List<String> values = (List) headers.get(name);
        if (values != null && !values.isEmpty()) {
            return (String[]) values.toArray(new String[values.size()]);
        }
        return EMPTY_STRINGS;
    }

    public String parameter(String headerName, String paramName) {
        return getParam(header(headerName), paramName);
    }

    public Map parameters(String headerName) {
        return getParams(header(headerName));
    }

    protected Map getParams(String header) {
        String value;
        int length;
        if (header == null || header.length() == 0) {
            return Collections.emptyMap();
        }
        int headerLength = header.length();
        int start = header.indexOf(59) + 1;
        if (start == 0 || start == headerLength) {
            return Collections.emptyMap();
        }
        int end = header.indexOf(59, start);
        if (end == -1) {
            end = headerLength;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (start < end) {
            int nameEnd = header.indexOf(61, start);
            if (nameEnd != -1 && nameEnd < end) {
                String name = header.substring(start, nameEnd).trim();
                if (name.length() > 0 && (length = (value = header.substring(nameEnd + 1, end).trim()).length()) != 0) {
                    if (length > 2 && '\"' == value.charAt(0) && '\"' == value.charAt(length - 1)) {
                        linkedHashMap.put(name, value.substring(1, length - 1));
                    } else {
                        linkedHashMap.put(name, value);
                    }
                }
            }
            start = end + 1;
            end = header.indexOf(59, start);
            if (end == -1) {
                end = headerLength;
            }
        }
        return linkedHashMap;
    }

    protected String getParam(String value, String paramName) {
        String paramValue;
        int valueLength;
        if (value == null || value.length() == 0) {
            return null;
        }
        int length = value.length();
        int start = value.indexOf(59) + 1;
        if (start == 0 || start == length) {
            return null;
        }
        int end = value.indexOf(59, start);
        if (end == -1) {
            end = length;
        }
        while (start < end) {
            int nameEnd = value.indexOf(61, start);
            if (nameEnd != -1 && nameEnd < end && paramName.equals(value.substring(start, nameEnd).trim()) && (valueLength = (paramValue = value.substring(nameEnd + 1, end).trim()).length()) != 0) {
                if (valueLength > 2 && '\"' == paramValue.charAt(0) && '\"' == paramValue.charAt(valueLength - 1)) {
                    return paramValue.substring(1, valueLength - 1);
                }
                return paramValue;
            }
            start = end + 1;
            end = value.indexOf(59, start);
            if (end == -1) {
                end = length;
            }
        }
        return null;
    }

    public String charset() {
        return parameter("Content-Type", "charset");
    }

    public HttpRequest userAgent(String userAgent) {
        return header("User-Agent", userAgent);
    }

    public HttpRequest referer(String referer) {
        return header("Referer", referer);
    }

    public HttpRequest useCaches(boolean useCaches) {
        getConnection().setUseCaches(useCaches);
        return this;
    }

    public HttpRequest acceptEncoding(String acceptEncoding) {
        return header("Accept-Encoding", acceptEncoding);
    }

    public HttpRequest acceptGzipEncoding() {
        return acceptEncoding("gzip");
    }

    public HttpRequest acceptCharset(String acceptCharset) {
        return header("Accept-Charset", acceptCharset);
    }

    public String contentEncoding() {
        return header("Content-Encoding");
    }

    public String server() {
        return header("Server");
    }

    public long date() {
        return dateHeader("Date");
    }

    public String cacheControl() {
        return header("Cache-Control");
    }

    public String eTag() {
        return header("ETag");
    }

    public long expires() {
        return dateHeader("Expires");
    }

    public long lastModified() {
        return dateHeader("Last-Modified");
    }

    public String location() {
        return header("Location");
    }

    public HttpRequest authorization(String authorization) {
        return header("Authorization", authorization);
    }

    public HttpRequest proxyAuthorization(String proxyAuthorization) {
        return header("Proxy-Authorization", proxyAuthorization);
    }

    public HttpRequest basic(String name, String password) {
        return authorization("Basic " + Base64.encode(name + ':' + password));
    }

    public HttpRequest proxyBasic(String name, String password) {
        return proxyAuthorization("Basic " + Base64.encode(name + ':' + password));
    }

    public HttpRequest ifModifiedSince(long ifModifiedSince) {
        getConnection().setIfModifiedSince(ifModifiedSince);
        return this;
    }

    public HttpRequest ifNoneMatch(String ifNoneMatch) {
        return header("If-None-Match", ifNoneMatch);
    }

    public HttpRequest contentType(String contentType) {
        return contentType(contentType, null);
    }

    public HttpRequest contentType(String contentType, String charset) {
        if (charset != null && charset.length() > 0) {
            return header("Content-Type", contentType + "; charset=" + charset);
        }
        return header("Content-Type", contentType);
    }

    public String contentType() {
        return header("Content-Type");
    }

    public int contentLength() {
        return intHeader("Content-Length");
    }

    public HttpRequest contentLength(String contentLength) {
        return contentLength(Integer.parseInt(contentLength));
    }

    public HttpRequest contentLength(int contentLength) {
        getConnection().setFixedLengthStreamingMode(contentLength);
        return this;
    }

    public HttpRequest accept(String accept) {
        return header("Accept", accept);
    }

    public HttpRequest acceptJson() {
        return accept("application/json");
    }

    class 8 extends CloseOperation {
        final /* synthetic */ InputStream val$input;
        final /* synthetic */ OutputStream val$output;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        8(Closeable closeable, boolean ignoreCloseExceptions, InputStream inputStream, OutputStream outputStream) {
            super(closeable, ignoreCloseExceptions);
            this.val$input = inputStream;
            this.val$output = outputStream;
        }

        public HttpRequest run() throws IOException {
            byte[] buffer = new byte[HttpRequest.-$$Nest$fgetbufferSize(HttpRequest.this)];
            while (true) {
                int read = this.val$input.read(buffer);
                if (read != -1) {
                    this.val$output.write(buffer, 0, read);
                    HttpRequest httpRequest = HttpRequest.this;
                    HttpRequest.-$$Nest$fputtotalWritten(httpRequest, HttpRequest.-$$Nest$fgettotalWritten(httpRequest) + read);
                    HttpRequest.-$$Nest$fgetprogress(HttpRequest.this).onUpload(HttpRequest.-$$Nest$fgettotalWritten(HttpRequest.this), HttpRequest.-$$Nest$fgettotalSize(HttpRequest.this));
                } else {
                    return HttpRequest.this;
                }
            }
        }
    }

    protected HttpRequest copy(InputStream input, OutputStream output) throws IOException {
        return (HttpRequest) new 8(input, this.ignoreCloseExceptions, input, output).call();
    }

    class 9 extends CloseOperation {
        final /* synthetic */ Reader val$input;
        final /* synthetic */ Writer val$output;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        9(Closeable closeable, boolean ignoreCloseExceptions, Reader reader, Writer writer) {
            super(closeable, ignoreCloseExceptions);
            this.val$input = reader;
            this.val$output = writer;
        }

        public HttpRequest run() throws IOException {
            char[] buffer = new char[HttpRequest.-$$Nest$fgetbufferSize(HttpRequest.this)];
            while (true) {
                int read = this.val$input.read(buffer);
                if (read != -1) {
                    this.val$output.write(buffer, 0, read);
                    HttpRequest httpRequest = HttpRequest.this;
                    HttpRequest.-$$Nest$fputtotalWritten(httpRequest, HttpRequest.-$$Nest$fgettotalWritten(httpRequest) + read);
                    HttpRequest.-$$Nest$fgetprogress(HttpRequest.this).onUpload(HttpRequest.-$$Nest$fgettotalWritten(HttpRequest.this), -1L);
                } else {
                    return HttpRequest.this;
                }
            }
        }
    }

    protected HttpRequest copy(Reader input, Writer output) throws IOException {
        return (HttpRequest) new 9(input, this.ignoreCloseExceptions, input, output).call();
    }

    public HttpRequest progress(UploadProgress callback) {
        if (callback == null) {
            this.progress = UploadProgress.DEFAULT;
        } else {
            this.progress = callback;
        }
        return this;
    }

    private HttpRequest incrementTotalSize(long size) {
        if (this.totalSize == -1) {
            this.totalSize = 0L;
        }
        this.totalSize += size;
        return this;
    }

    protected HttpRequest closeOutput() throws IOException {
        progress(null);
        if (this.output == null) {
            return this;
        }
        if (this.multipart) {
            this.output.write("\r\n--00content0boundary00--\r\n");
        }
        if (this.ignoreCloseExceptions) {
            try {
                this.output.close();
            } catch (IOException e) {
            }
        } else {
            this.output.close();
        }
        this.output = null;
        return this;
    }

    protected HttpRequest closeOutputQuietly() throws HttpRequestException {
        try {
            return closeOutput();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    protected HttpRequest openOutput() throws IOException {
        if (this.output != null) {
            return this;
        }
        getConnection().setDoOutput(true);
        String charset = getParam(getConnection().getRequestProperty("Content-Type"), "charset");
        this.output = new RequestOutputStream(getConnection().getOutputStream(), charset, this.bufferSize);
        return this;
    }

    protected HttpRequest startPart() throws IOException {
        if (!this.multipart) {
            this.multipart = true;
            contentType("multipart/form-data; boundary=00content0boundary00").openOutput();
            this.output.write("--00content0boundary00\r\n");
        } else {
            this.output.write("\r\n--00content0boundary00\r\n");
        }
        return this;
    }

    protected HttpRequest writePartHeader(String name, String filename) throws IOException {
        return writePartHeader(name, filename, null);
    }

    protected HttpRequest writePartHeader(String name, String filename, String contentType) throws IOException {
        StringBuilder partBuffer = new StringBuilder();
        partBuffer.append("form-data; name=\"").append(name);
        if (filename != null) {
            partBuffer.append("\"; filename=\"").append(filename);
        }
        partBuffer.append('\"');
        partHeader("Content-Disposition", partBuffer.toString());
        if (contentType != null) {
            partHeader("Content-Type", contentType);
        }
        return send("\r\n");
    }

    public HttpRequest part(String name, String part) {
        return part(name, (String) null, part);
    }

    public HttpRequest part(String name, String filename, String part) throws HttpRequestException {
        return part(name, filename, (String) null, part);
    }

    public HttpRequest part(String name, String filename, String contentType, String part) throws HttpRequestException {
        try {
            startPart();
            writePartHeader(name, filename, contentType);
            this.output.write(part);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest part(String name, Number part) throws HttpRequestException {
        return part(name, (String) null, part);
    }

    public HttpRequest part(String name, String filename, Number part) throws HttpRequestException {
        return part(name, filename, part != null ? part.toString() : null);
    }

    public HttpRequest part(String name, File part) throws HttpRequestException {
        return part(name, (String) null, part);
    }

    public HttpRequest part(String name, String filename, File part) throws HttpRequestException {
        return part(name, filename, (String) null, part);
    }

    public HttpRequest part(String name, String filename, String contentType, File part) throws HttpRequestException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(part));
            incrementTotalSize(part.length());
            return part(name, filename, contentType, (InputStream) bufferedInputStream);
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest part(String name, InputStream part) throws HttpRequestException {
        return part(name, (String) null, (String) null, part);
    }

    public HttpRequest part(String name, String filename, String contentType, InputStream part) throws HttpRequestException {
        try {
            startPart();
            writePartHeader(name, filename, contentType);
            copy(part, (OutputStream) this.output);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest partHeader(String name, String value) throws HttpRequestException {
        return send((CharSequence) name).send(": ").send((CharSequence) value).send("\r\n");
    }

    public HttpRequest send(File input) throws HttpRequestException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(input));
            incrementTotalSize(input.length());
            return send((InputStream) bufferedInputStream);
        } catch (FileNotFoundException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest send(byte[] input) throws HttpRequestException {
        if (input != null) {
            incrementTotalSize(input.length);
        }
        return send((InputStream) new ByteArrayInputStream(input));
    }

    public HttpRequest send(InputStream input) throws HttpRequestException {
        try {
            openOutput();
            copy(input, (OutputStream) this.output);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest send(Reader input) throws HttpRequestException {
        try {
            openOutput();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.output, RequestOutputStream.-$$Nest$fgetencoder(this.output).charset());
            return (HttpRequest) new 10(outputStreamWriter, input, outputStreamWriter).call();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    class 10 extends FlushOperation {
        final /* synthetic */ Reader val$input;
        final /* synthetic */ Writer val$writer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        10(Flushable flushable, Reader reader, Writer writer) {
            super(flushable);
            this.val$input = reader;
            this.val$writer = writer;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public HttpRequest run() throws IOException {
            return HttpRequest.this.copy(this.val$input, this.val$writer);
        }
    }

    public HttpRequest send(CharSequence value) throws HttpRequestException {
        try {
            openOutput();
            this.output.write(value.toString());
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public OutputStreamWriter writer() throws HttpRequestException {
        try {
            openOutput();
            return new OutputStreamWriter(this.output, RequestOutputStream.-$$Nest$fgetencoder(this.output).charset());
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest form(Map map) throws HttpRequestException {
        return form(map, "UTF-8");
    }

    public HttpRequest form(Map.Entry entry) throws HttpRequestException {
        return form(entry, "UTF-8");
    }

    public HttpRequest form(Map.Entry entry, String charset) throws HttpRequestException {
        return form(entry.getKey(), entry.getValue(), charset);
    }

    public HttpRequest form(Object name, Object value) throws HttpRequestException {
        return form(name, value, "UTF-8");
    }

    public HttpRequest form(Object name, Object value, String charset) throws HttpRequestException {
        boolean first = !this.form;
        if (first) {
            contentType("application/x-www-form-urlencoded", charset);
            this.form = true;
        }
        String charset2 = getValidCharset(charset);
        try {
            openOutput();
            if (!first) {
                this.output.write(38);
            }
            this.output.write(URLEncoder.encode(name.toString(), charset2));
            this.output.write(61);
            if (value != null) {
                this.output.write(URLEncoder.encode(value.toString(), charset2));
            }
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest form(Map map, String charset) throws HttpRequestException {
        if (!map.isEmpty()) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                form((Map.Entry) entry, charset);
            }
        }
        return this;
    }

    public HttpRequest pinToCerts() throws HttpRequestException {
        HttpsURLConnection connection = getConnection();
        if (connection instanceof HttpsURLConnection) {
            connection.setSSLSocketFactory(getPinnedFactory());
            return this;
        }
        IOException e = new IOException("You must use a https url to use ssl pinning");
        throw new HttpRequestException(e);
    }

    public HttpRequest trustAllCerts() throws HttpRequestException {
        HttpsURLConnection connection = getConnection();
        if (connection instanceof HttpsURLConnection) {
            connection.setSSLSocketFactory(getTrustedFactory());
        }
        return this;
    }

    public HttpRequest trustAllHosts() {
        HttpsURLConnection connection = getConnection();
        if (connection instanceof HttpsURLConnection) {
            connection.setHostnameVerifier(getTrustedVerifier());
        }
        return this;
    }

    public URL url() {
        return getConnection().getURL();
    }

    public String method() {
        return getConnection().getRequestMethod();
    }

    public HttpRequest useProxy(String proxyHost, int proxyPort) {
        if (this.connection != null) {
            throw new IllegalStateException("The connection has already been created. This method must be called before reading or writing to the request.");
        }
        this.httpProxyHost = proxyHost;
        this.httpProxyPort = proxyPort;
        return this;
    }

    public HttpRequest followRedirects(boolean followRedirects) {
        getConnection().setInstanceFollowRedirects(followRedirects);
        return this;
    }
}
