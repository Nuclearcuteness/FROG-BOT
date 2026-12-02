package p100L4;

import android.content.Context;
import android.net.Uri;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: L4.d */
/* loaded from: classes3.dex */
public final class C2881d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10354q;

    /* renamed from: r */
    public final /* synthetic */ Context f10355r;

    /* renamed from: s */
    public final /* synthetic */ Uri f10356s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2881d(Context context, Uri uri, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10355r = context;
        this.f10356s = uri;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2881d) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2881d c2881d = new C2881d(this.f10355r, this.f10356s, interfaceC2717d);
        c2881d.f10354q = obj;
        return c2881d;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Context context = this.f10355r;
        try {
            m7903z = context.getContentResolver().openInputStream(this.f10356s);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            return null;
        }
        return m7903z;
    }
}
