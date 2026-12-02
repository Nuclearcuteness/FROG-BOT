package p320k5;

import android.net.Uri;
import java.io.File;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7034a;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p361p2.AbstractC10575p;
import p361p2.C10572m;
import p361p2.C10573n;

/* renamed from: k5.J2 */
/* loaded from: classes3.dex */
public final class C9078J2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38063q;

    /* renamed from: r */
    public /* synthetic */ Object f38064r;

    /* renamed from: s */
    public final /* synthetic */ C10572m f38065s;

    /* renamed from: t */
    public final /* synthetic */ C10573n f38066t;

    /* renamed from: u */
    public final /* synthetic */ C9162S6 f38067u;

    /* renamed from: v */
    public final /* synthetic */ File f38068v;

    /* renamed from: w */
    public final /* synthetic */ AbstractC10575p f38069w;

    /* renamed from: x */
    public final /* synthetic */ long f38070x;

    /* renamed from: y */
    public final /* synthetic */ C9127O6 f38071y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9078J2(C10572m c10572m, C10573n c10573n, C9162S6 c9162s6, File file, AbstractC10575p abstractC10575p, long j8, C9127O6 c9127o6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38065s = c10572m;
        this.f38066t = c10573n;
        this.f38067u = c9162s6;
        this.f38068v = file;
        this.f38069w = abstractC10575p;
        this.f38070x = j8;
        this.f38071y = c9127o6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9078J2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9127O6 c9127o6 = this.f38071y;
        C9078J2 c9078j2 = new C9078J2(this.f38065s, this.f38066t, this.f38067u, this.f38068v, this.f38069w, this.f38070x, c9127o6, interfaceC2717d);
        c9078j2.f38064r = obj;
        return c9078j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r11.mo13253A(r20) == r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009e, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
    
        if (r1 == r10) goto L30;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9127O6 c9127o6;
        InterfaceC7641I interfaceC7641I;
        String str;
        Object obj2;
        File file;
        C10573n c10573n;
        int i8;
        Object m15228s;
        Uri uri;
        int i9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f38063q;
        File file2 = this.f38068v;
        C10573n c10573n2 = this.f38066t;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38064r;
            C9127O6 c9127o62 = this.f38071y;
            C10572m c10572m = this.f38065s;
            if (c10572m != null) {
                c9127o6 = c9127o62;
                interfaceC7641I = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9069I2(c10572m.f44845a, file2, this.f38069w, this.f38070x, c9127o6, this.f38067u, null), 3);
            } else {
                c9127o6 = c9127o62;
                interfaceC7641I = null;
            }
            if (c10573n2 == null || (uri = c10573n2.f44849a) == null || (str = uri.toString()) == null) {
                str = this.f38067u.f38518b;
            }
            String str2 = str;
            this.f38064r = interfaceC7641I;
            this.f38063q = 1;
            obj2 = null;
            file = file2;
            c10573n = c10573n2;
            i8 = 2;
            m15228s = C9105M2.m15228s(file, this.f38069w, this.f38070x, c9127o6, this.f38067u, str2, "picture", true, this);
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                file = file2;
                c10573n = c10573n2;
                File file3 = new File(file, "broadcast.m3u8");
                if (c10573n != null) {
                    i9 = c10573n.f44850b.f18560j;
                    if (i9 < 100000) {
                        i9 = 100000;
                    }
                } else {
                    i9 = 2000000;
                }
                AbstractC4000l.m7140B0(file3, "#EXTM3U\n#EXT-X-MEDIA:TYPE=AUDIO,GROUP-ID=\"eng\",NAME=\"English\",LANGUAGE=\"en\",DEFAULT=YES,AUTOSELECT=YES,URI=\"sound/media.m3u8\"\n#EXT-X-STREAM-INF:BANDWIDTH=" + i9 + ",AUDIO=\"eng\"\npicture/media.m3u8\n", AbstractC7034a.f28352a);
                return file3;
            }
            InterfaceC7641I interfaceC7641I2 = (InterfaceC7641I) this.f38064r;
            AbstractC4759u.m7881Y(obj);
            interfaceC7641I = interfaceC7641I2;
            obj2 = null;
            file = file2;
            i8 = 2;
            m15228s = obj;
            c10573n = c10573n2;
        }
        File file4 = (File) m15228s;
        if (interfaceC7641I == null) {
            return file4;
        }
        this.f38064r = obj2;
        this.f38063q = i8;
    }
}
