package p320k5;

import android.content.Context;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;

/* renamed from: k5.A1 */
/* loaded from: classes3.dex */
public final class C8996A1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Uri f37667q;

    /* renamed from: r */
    public final /* synthetic */ Context f37668r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f37669s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8996A1(Uri uri, Context context, C9132P2 c9132p2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37667q = uri;
        this.f37668r = context;
        this.f37669s = c9132p2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8996A1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8996A1(this.f37667q, this.f37668r, this.f37669s, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0090 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:8:0x004f, B:10:0x0059, B:16:0x007e, B:19:0x0087, B:21:0x0090, B:23:0x0096, B:24:0x009d, B:44:0x006b), top: B:7:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0102  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String string;
        String str;
        String extractMetadata;
        C9132P2 c9132p2;
        int i8;
        int i9;
        Long m12395M0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Uri uri = this.f37667q;
        if (!AbstractC5444k.m9023c(uri.getScheme(), "content")) {
            throw new IllegalArgumentException("Choose an audio file on this device.");
        }
        Context context = this.f37668r;
        Cursor query = context.getContentResolver().query(this.f37667q, new String[]{"_display_name"}, null, null, null);
        String str2 = null;
        if (query != null) {
            try {
                string = query.moveToFirst() ? query.getString(0) : null;
                query.close();
            } finally {
            }
        } else {
            string = null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(context, uri);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(7);
            if (extractMetadata2 != null) {
                if (AbstractC7049p.m12354c1(extractMetadata2)) {
                    extractMetadata2 = null;
                }
                if (extractMetadata2 == null) {
                }
                str = extractMetadata2;
                extractMetadata = mediaMetadataRetriever.extractMetadata(2);
                if (extractMetadata == null) {
                    extractMetadata = "";
                }
                String str3 = extractMetadata;
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                long longValue = (extractMetadata3 != null || (m12395M0 = AbstractC7056w.m12395M0(extractMetadata3)) == null) ? 0L : m12395M0.longValue();
                C9466z1 c9466z1 = C9466z1.f39967a;
                String uri2 = uri.toString();
                AbstractC5444k.m9027g(uri2, "toString(...)");
                C9132P2 m15267a = C9132P2.m15267a(C9466z1.m15708h("document:" + uri, str, "AUDIO", str3, "", uri2, "On this device", 0, 0, null, 896), null, null, null, 0, 0, null, null, null, null, null, null, null, (int) AbstractC3487a.m6303G(longValue / 1000, 0L, 2147483647L), null, null, 14680063);
                mediaMetadataRetriever.release();
                c9132p2 = this.f37669s;
                if (c9132p2 != null) {
                    C9042F2 c9042f2 = C9042F2.f37831a;
                    if (!C9042F2.m15153p(m15267a.f38352c, m15267a.f38367r, c9132p2.f38352c, c9132p2.f38367r) || (i8 = m15267a.f38371v) <= 0 || ((i9 = c9132p2.f38371v) > 0 && Math.abs(i9 - i8) > Math.max(5, i9 / 50))) {
                        throw new IllegalArgumentException("Choose the full recording with this title and artist.");
                    }
                }
                context.getContentResolver().takePersistableUriPermission(uri, 1);
                return m15267a;
            }
            if (string != null) {
                String m12330B1 = AbstractC7049p.m12330B1('.', string, string);
                if (!AbstractC7049p.m12354c1(m12330B1)) {
                    str2 = m12330B1;
                }
            }
            if (str2 != null) {
                str = str2;
                extractMetadata = mediaMetadataRetriever.extractMetadata(2);
                if (extractMetadata == null) {
                }
                String str32 = extractMetadata;
                String extractMetadata32 = mediaMetadataRetriever.extractMetadata(9);
                if (extractMetadata32 != null) {
                }
                C9466z1 c9466z12 = C9466z1.f39967a;
                String uri22 = uri.toString();
                AbstractC5444k.m9027g(uri22, "toString(...)");
                C9132P2 m15267a2 = C9132P2.m15267a(C9466z1.m15708h("document:" + uri, str, "AUDIO", str32, "", uri22, "On this device", 0, 0, null, 896), null, null, null, 0, 0, null, null, null, null, null, null, null, (int) AbstractC3487a.m6303G(longValue / 1000, 0L, 2147483647L), null, null, 14680063);
                mediaMetadataRetriever.release();
                c9132p2 = this.f37669s;
                if (c9132p2 != null) {
                }
                context.getContentResolver().takePersistableUriPermission(uri, 1);
                return m15267a2;
            }
            extractMetadata2 = "Audio file";
            str = extractMetadata2;
            extractMetadata = mediaMetadataRetriever.extractMetadata(2);
            if (extractMetadata == null) {
            }
            String str322 = extractMetadata;
            String extractMetadata322 = mediaMetadataRetriever.extractMetadata(9);
            if (extractMetadata322 != null) {
            }
            C9466z1 c9466z122 = C9466z1.f39967a;
            String uri222 = uri.toString();
            AbstractC5444k.m9027g(uri222, "toString(...)");
            C9132P2 m15267a22 = C9132P2.m15267a(C9466z1.m15708h("document:" + uri, str, "AUDIO", str322, "", uri222, "On this device", 0, 0, null, 896), null, null, null, 0, 0, null, null, null, null, null, null, null, (int) AbstractC3487a.m6303G(longValue / 1000, 0L, 2147483647L), null, null, 14680063);
            mediaMetadataRetriever.release();
            c9132p2 = this.f37669s;
            if (c9132p2 != null) {
            }
            context.getContentResolver().takePersistableUriPermission(uri, 1);
            return m15267a22;
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }
}
