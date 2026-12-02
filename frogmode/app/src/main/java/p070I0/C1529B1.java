package p070I0;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p313j7.C8944b;
import p313j7.C8947e;
import p322k7.InterfaceC9519i;

/* renamed from: I0.B1 */
/* loaded from: classes.dex */
public final class C1529B1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C8944b f5372q;

    /* renamed from: r */
    public int f5373r;

    /* renamed from: s */
    public /* synthetic */ Object f5374s;

    /* renamed from: t */
    public final /* synthetic */ ContentResolver f5375t;

    /* renamed from: u */
    public final /* synthetic */ Uri f5376u;

    /* renamed from: v */
    public final /* synthetic */ C1532C1 f5377v;

    /* renamed from: w */
    public final /* synthetic */ C8947e f5378w;

    /* renamed from: x */
    public final /* synthetic */ Context f5379x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1529B1(ContentResolver contentResolver, Uri uri, C1532C1 c1532c1, C8947e c8947e, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5375t = contentResolver;
        this.f5376u = uri;
        this.f5377v = c1532c1;
        this.f5378w = c8947e;
        this.f5379x = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1529B1) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8947e c8947e = this.f5378w;
        C1529B1 c1529b1 = new C1529B1(this.f5375t, this.f5376u, this.f5377v, c8947e, this.f5379x, interfaceC2717d);
        c1529b1.f5374s = obj;
        return c1529b1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
    
        if (r6.mo2j(r7, r10) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:9:0x0044, B:15:0x0055, B:17:0x005d, B:25:0x002c, B:27:0x003d), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC9519i interfaceC9519i;
        C8944b c8944b;
        InterfaceC9519i interfaceC9519i2;
        C8944b c8944b2;
        Object m14912b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5373r;
        C1532C1 c1532c1 = this.f5377v;
        ContentResolver contentResolver = this.f5375t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC9519i = (InterfaceC9519i) this.f5374s;
                contentResolver.registerContentObserver(this.f5376u, false, c1532c1);
                c8944b = new C8944b(this.f5378w);
                this.f5374s = interfaceC9519i;
                this.f5372q = c8944b;
                this.f5373r = 1;
                m14912b = c8944b.m14912b(this);
                if (m14912b != enumC2975a) {
                }
            } else if (i8 == 1) {
                c8944b2 = this.f5372q;
                interfaceC9519i2 = (InterfaceC9519i) this.f5374s;
                AbstractC4759u.m7881Y(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8944b2 = this.f5372q;
                interfaceC9519i2 = (InterfaceC9519i) this.f5374s;
                AbstractC4759u.m7881Y(obj);
                interfaceC9519i = interfaceC9519i2;
                c8944b = c8944b2;
                this.f5374s = interfaceC9519i;
                this.f5372q = c8944b;
                this.f5373r = 1;
                m14912b = c8944b.m14912b(this);
                if (m14912b != enumC2975a) {
                    return enumC2975a;
                }
                C8944b c8944b3 = c8944b;
                interfaceC9519i2 = interfaceC9519i;
                obj = m14912b;
                c8944b2 = c8944b3;
                if (((Boolean) obj).booleanValue()) {
                    contentResolver.unregisterContentObserver(c1532c1);
                    return C0900B.f3255a;
                }
                c8944b2.m14913c();
                Float f8 = new Float(Settings.Global.getFloat(this.f5379x.getContentResolver(), "animator_duration_scale", 1.0f));
                this.f5374s = interfaceC9519i2;
                this.f5372q = c8944b2;
                this.f5373r = 2;
            }
        } catch (Throwable th) {
            contentResolver.unregisterContentObserver(c1532c1);
            throw th;
        }
    }
}
