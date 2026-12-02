package p282g5;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5115V0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6455j;
import p293h7.InterfaceC7631D;
import p359p0.C10532h;

/* renamed from: g5.f */
/* loaded from: classes3.dex */
public final class C7500f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f30940q;

    /* renamed from: r */
    public final /* synthetic */ int f30941r;

    /* renamed from: s */
    public final /* synthetic */ Bitmap f30942s;

    /* renamed from: t */
    public final /* synthetic */ boolean f30943t;

    /* renamed from: u */
    public final /* synthetic */ float f30944u;

    /* renamed from: v */
    public final /* synthetic */ boolean f30945v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7500f(int i8, int i9, Bitmap bitmap, boolean z8, float f8, boolean z9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30940q = i8;
        this.f30941r = i9;
        this.f30942s = bitmap;
        this.f30943t = z8;
        this.f30944u = f8;
        this.f30945v = z9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7500f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7500f(this.f30940q, this.f30941r, this.f30942s, this.f30943t, this.f30944u, this.f30945v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C6455j c6455j;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int i8 = this.f30940q;
        int i9 = this.f30941r;
        Bitmap createBitmap = Bitmap.createBitmap(i8, i9, config);
        AbstractC5444k.m9027g(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        Bitmap bitmap = this.f30942s;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        C5115V0 c5115v0 = AbstractC7501g.f30946a;
        float f8 = i8 / i9;
        float f9 = width;
        float f10 = height;
        if (f9 / f10 > f8) {
            int m6301E = AbstractC3487a.m6301E(AbstractC5779a.m9570M(f10 * f8), 1, width);
            int i10 = (width - m6301E) / 2;
            c6455j = new C6455j(i10, 0, m6301E + i10, height);
        } else {
            int m6301E2 = AbstractC3487a.m6301E(AbstractC5779a.m9570M(f9 / f8), 1, height);
            int i11 = (height - m6301E2) / 2;
            c6455j = new C6455j(0, i11, width, m6301E2 + i11);
        }
        canvas.drawBitmap(bitmap, new Rect(c6455j.f25994a, c6455j.f25995b, c6455j.f25996c, c6455j.f25997d), new Rect(0, 0, i8, i9), new Paint(2));
        boolean z8 = this.f30943t;
        if (z8) {
            AbstractC5427e.m8923g(createBitmap, AbstractC3487a.m6301E(Math.min(i8, i9) / 45, 4, 16));
        }
        float f11 = this.f30944u;
        canvas.drawColor(Color.argb(AbstractC5779a.m9570M(255 * f11), 0, 0, 0));
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder m517r = AbstractC0203L.m517r(bitmap.getWidth(), bitmap.getHeight(), "App background baked ", "x", " -> ");
        AbstractC5147m.m8424C(m517r, i8, "x", i9, " blur=");
        m517r.append(z8);
        m517r.append(" dim=");
        m517r.append(f11);
        m517r.append(" lowRam=");
        m517r.append(this.f30945v);
        c3057n0.m5415e(m517r.toString());
        return new C10532h(createBitmap);
    }
}
