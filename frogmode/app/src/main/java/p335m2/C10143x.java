package p335m2;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.support.v4.media.session.HandlerC6053q;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p129P.AbstractC3489c;
import p172U1.AbstractC4687g;
import p172U1.C4699m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p246c3.AbstractC6486p;
import p246c3.C6483m;
import p262e2.InterfaceC6934a;
import p288h2.C7557r;
import p304j$.util.Objects;
import p315k0.AbstractC8965a;
import p320k5.C9091K6;

/* renamed from: m2.x */
/* loaded from: classes3.dex */
public final class C10143x implements InterfaceC10140u {

    /* renamed from: p */
    public static final C9091K6 f43398p = new C9091K6(3);

    /* renamed from: m */
    public final UUID f43399m;

    /* renamed from: n */
    public final MediaDrm f43400n;

    /* renamed from: o */
    public int f43401o;

    public C10143x(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = AbstractC4687g.f18335b;
        AbstractC3489c.m6488y("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.f43399m = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(AbstractC4687g.f18336c)) ? uuid : uuid2);
        this.f43400n = mediaDrm;
        this.f43401o = 1;
        if (AbstractC4687g.f18337d.equals(uuid) && "ASUS_Z00AD".equals(Build.MODEL)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: E */
    public final byte[] mo8962E(byte[] bArr, byte[] bArr2) {
        if (AbstractC4687g.f18336c.equals(this.f43399m) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(AbstractC5617G.m9311q(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                    if (i8 != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i8);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(StandardCharsets.UTF_8);
            } catch (JSONException e3) {
                AbstractC5622e.m9358e("ClearKeyUtil", "Failed to adjust response data: ".concat(AbstractC5617G.m9311q(bArr2)), e3);
            }
        }
        return this.f43400n.provideKeyResponse(bArr, bArr2);
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: I */
    public final C10139t mo8965I() {
        MediaDrm.ProvisionRequest provisionRequest = this.f43400n.getProvisionRequest();
        return new C10139t(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: K */
    public final void mo8967K(byte[] bArr) {
        this.f43400n.provideProvisionResponse(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01bf, code lost:
    
        if (r6 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0256, code lost:
    
        if (p304j$.util.Objects.equals(r3, "aidl-1") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b9, code lost:
    
        if ("AFTT".equals(r6) == false) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0270  */
    @Override // p335m2.InterfaceC10140u
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C10138s mo8968M(byte[] bArr, List list, int i8, HashMap hashMap) {
        byte[] bArr2;
        String str;
        String str2;
        C4699m c4699m;
        byte[] bArr3;
        C6483m m11251j;
        UUID uuid = this.f43399m;
        C4699m c4699m2 = null;
        if (list != null) {
            if (AbstractC4687g.f18337d.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    C4699m c4699m3 = (C4699m) list.get(0);
                    int i9 = 0;
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        C4699m c4699m4 = (C4699m) list.get(i10);
                        byte[] bArr4 = c4699m4.f18389q;
                        bArr4.getClass();
                        if (Objects.equals(c4699m4.f18388p, c4699m3.f18388p) && Objects.equals(c4699m4.f18387o, c4699m3.f18387o) && AbstractC6486p.m11251j(bArr4) != null) {
                            i9 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i9];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr6 = ((C4699m) list.get(i12)).f18389q;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i11, length);
                        i11 += length;
                    }
                    c4699m = new C4699m(c4699m3.f18386n, c4699m3.f18387o, c4699m3.f18388p, bArr5);
                }
                for (int i13 = 0; i13 < list.size(); i13++) {
                    C4699m c4699m5 = (C4699m) list.get(i13);
                    byte[] bArr7 = c4699m5.f18389q;
                    bArr7.getClass();
                    C6483m m11251j2 = AbstractC6486p.m11251j(bArr7);
                    int i14 = m11251j2 == null ? -1 : m11251j2.f26159n;
                    int i15 = Build.VERSION.SDK_INT;
                    if ((i15 < 23 && i14 == 0) || (i15 >= 23 && i14 == 1)) {
                        c4699m = c4699m5;
                        break;
                    }
                }
                c4699m = (C4699m) list.get(0);
            } else {
                c4699m = (C4699m) list.get(0);
            }
            byte[] bArr8 = c4699m.f18389q;
            bArr8.getClass();
            UUID uuid2 = AbstractC4687g.f18338e;
            if (uuid2.equals(uuid)) {
                byte[] m11252k = AbstractC6486p.m11252k(uuid, bArr8);
                if (m11252k != null) {
                    bArr8 = m11252k;
                }
                C5642y c5642y = new C5642y(bArr8);
                int m9422p = c5642y.m9422p();
                short m9424r = c5642y.m9424r();
                short m9424r2 = c5642y.m9424r();
                if (m9424r == 1 && m9424r2 == 1) {
                    short m9424r3 = c5642y.m9424r();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String m9432z = c5642y.m9432z(m9424r3, charset);
                    if (!m9432z.contains("<LA_URL>")) {
                        int indexOf = m9432z.indexOf("</DATA>");
                        if (indexOf == -1) {
                            AbstractC5622e.m9364k("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str3 = m9432z.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + m9432z.substring(indexOf);
                        int i16 = m9422p + 52;
                        ByteBuffer allocate = ByteBuffer.allocate(i16);
                        allocate.order(ByteOrder.LITTLE_ENDIAN);
                        allocate.putInt(i16);
                        allocate.putShort(m9424r);
                        allocate.putShort(m9424r2);
                        allocate.putShort((short) (str3.length() * 2));
                        allocate.put(str3.getBytes(charset));
                        bArr8 = allocate.array();
                    }
                } else {
                    AbstractC5622e.m9360g("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = AbstractC6486p.m11242a(uuid2, null, bArr8);
            }
            int i17 = Build.VERSION.SDK_INT;
            if (i17 < 27 && Objects.equals(uuid, AbstractC4687g.f18336c) && (m11251j = AbstractC6486p.m11251j(bArr8)) != null) {
                bArr8 = AbstractC6486p.m11242a(AbstractC4687g.f18335b, (UUID[]) m11251j.f26162q, (byte[]) m11251j.f26161p);
            }
            if (i17 >= 23 || !AbstractC4687g.f18337d.equals(uuid)) {
                if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                    String str4 = Build.MODEL;
                    if (!"AFTB".equals(str4)) {
                        if (!"AFTS".equals(str4)) {
                            if (!"AFTM".equals(str4)) {
                            }
                        }
                    }
                }
                bArr3 = bArr8;
                String str5 = c4699m.f18388p;
                str = (i17 < 26 && AbstractC4687g.f18336c.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
                bArr2 = bArr3;
                c4699m2 = c4699m;
            }
            bArr3 = AbstractC6486p.m11252k(uuid, bArr8);
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f43400n.getKeyRequest(bArr, bArr2, str, i8, hashMap);
        byte[] data = keyRequest.getData();
        if (AbstractC4687g.f18336c.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = AbstractC5617G.m9311q(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = this.f43400n.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && c4699m2 != null) {
                str2 = c4699m2.f18387o;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                keyRequest.getRequestType();
            }
            return new C10138s(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = c4699m2.f18387o;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
        }
        return new C10138s(defaultUrl, data);
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: Q */
    public final int mo8971Q() {
        return 2;
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: W */
    public final InterfaceC6934a mo8974W(byte[] bArr) {
        int i8 = Build.VERSION.SDK_INT;
        UUID uuid = this.f43399m;
        if (i8 < 27 && Objects.equals(uuid, AbstractC4687g.f18336c)) {
            uuid = AbstractC4687g.f18335b;
        }
        return new C10141v(uuid, bArr);
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: a */
    public final synchronized void mo8975a() {
        int i8 = this.f43401o - 1;
        this.f43401o = i8;
        if (i8 == 0) {
            this.f43400n.release();
        }
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: a0 */
    public final boolean mo8976a0(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        boolean equals;
        int securityLevel;
        boolean requiresSecureDecoder;
        int i8 = Build.VERSION.SDK_INT;
        UUID uuid = this.f43399m;
        if (i8 >= 31) {
            boolean equals2 = uuid.equals(AbstractC4687g.f18337d);
            MediaDrm mediaDrm = this.f43400n;
            if (equals2) {
                String propertyString = mediaDrm.getPropertyString("version");
                equals = (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
            } else {
                equals = uuid.equals(AbstractC4687g.f18336c);
            }
            if (equals) {
                securityLevel = mediaDrm.getSecurityLevel(bArr);
                requiresSecureDecoder = mediaDrm.requiresSecureDecoder(str, securityLevel);
                return requiresSecureDecoder;
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i8 >= 27 || !Objects.equals(uuid, AbstractC4687g.f18336c)) ? uuid : AbstractC4687g.f18335b, bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (MediaCryptoException unused) {
        }
        try {
            boolean requiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return requiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            boolean z8 = !uuid.equals(AbstractC4687g.f18336c);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            return z8;
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: b0 */
    public final byte[] mo8977b0() {
        return this.f43400n.openSession();
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: i */
    public final void mo8987i(byte[] bArr, byte[] bArr2) {
        this.f43400n.restoreKeys(bArr, bArr2);
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: k */
    public final Map mo8989k(byte[] bArr) {
        return this.f43400n.queryKeyStatus(bArr);
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: n */
    public final void mo8992n(byte[] bArr, C7557r c7557r) {
        boolean equals;
        MediaDrm.PlaybackComponent playbackComponent;
        LogSessionId unused;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                MediaDrm mediaDrm = this.f43400n;
                LogSessionId m13164a = c7557r.m13164a();
                unused = LogSessionId.LOG_SESSION_ID_NONE;
                equals = m13164a.equals(LogSessionId.LOG_SESSION_ID_NONE);
                if (equals) {
                    return;
                }
                playbackComponent = mediaDrm.getPlaybackComponent(bArr);
                playbackComponent.getClass();
                AbstractC8965a.m14971i(playbackComponent).setLogSessionId(m13164a);
            } catch (UnsupportedOperationException unused2) {
                AbstractC5622e.m9364k("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: o */
    public final void mo8993o(byte[] bArr) {
        this.f43400n.closeSession(bArr);
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: w */
    public final void mo8997w(final C10122c c10122c) {
        this.f43400n.setOnEventListener(new MediaDrm.OnEventListener() { // from class: m2.w
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i8, int i9, byte[] bArr2) {
                C10143x c10143x = C10143x.this;
                C10122c c10122c2 = c10122c;
                c10143x.getClass();
                HandlerC6053q handlerC6053q = c10122c2.f43343a.f43358I;
                handlerC6053q.getClass();
                handlerC6053q.obtainMessage(i8, bArr).sendToTarget();
            }
        });
    }
}
