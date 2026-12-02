package p273f5;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import p005A4.C0154b;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p222a.AbstractC5852a;
import p266e7.AbstractC7034a;
import p293h7.InterfaceC7631D;
import p423w7.C11862s;

/* renamed from: f5.g1 */
/* loaded from: classes3.dex */
public final class C7262g1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f29523q;

    /* renamed from: r */
    public final /* synthetic */ Uri f29524r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7262g1(Context context, Uri uri, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29523q = context;
        this.f29524r = uri;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7262g1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7262g1(this.f29523q, this.f29524r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InputStream openInputStream = this.f29523q.getContentResolver().openInputStream(this.f29524r);
        if (openInputStream == null) {
            AbstractC3656a.m6785J(EnumC3170a.f11367E0, new Object[0], "The document picker returned a file nothing could be read from.", null, null, 12);
            throw null;
        }
        try {
            String str = new String(AbstractC5852a.m9651N(openInputStream), AbstractC7034a.f28352a);
            openInputStream.close();
            C11862s c11862s = C0154b.f562a;
            return C0154b.m370a(str);
        } finally {
        }
    }
}
