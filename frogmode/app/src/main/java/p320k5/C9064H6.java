package p320k5;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.AbstractC6453h;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.InterfaceC7631D;
import p329l5.AbstractC9778V1;
import p380r4.AbstractC10782i;
import p380r4.C10781h;
import p380r4.C10789p;

/* renamed from: k5.H6 */
/* loaded from: classes3.dex */
public final class C9064H6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37962q;

    /* renamed from: r */
    public /* synthetic */ Object f37963r;

    /* renamed from: s */
    public final /* synthetic */ Context f37964s;

    /* renamed from: t */
    public final /* synthetic */ String f37965t;

    /* renamed from: u */
    public final /* synthetic */ File f37966u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9064H6(Context context, String str, File file, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37964s = context;
        this.f37965t = str;
        this.f37966u = file;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9064H6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9064H6 c9064h6 = new C9064H6(this.f37964s, this.f37965t, this.f37966u, interfaceC2717d);
        c9064h6.f37963r = obj;
        return c9064h6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37962q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f37963r;
            Context context = this.f37964s;
            C7494k m13007a = C7484a.m13007a(context);
            C10781h m15960v = AbstractC9778V1.m15960v(context, this.f37965t, new Integer(240), new Integer(360));
            this.f37963r = interfaceC7631D;
            this.f37962q = 1;
            obj = m13007a.m13011c(m15960v, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC10782i abstractC10782i = (AbstractC10782i) obj;
        if (abstractC10782i instanceof C10789p) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f37966u);
                try {
                    AbstractC6453h.m11079H(((C10789p) abstractC10782i).f45951a).compress(Bitmap.CompressFormat.JPEG, 84, fileOutputStream);
                    fileOutputStream.close();
                } finally {
                }
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        return C0900B.f3255a;
    }
}
