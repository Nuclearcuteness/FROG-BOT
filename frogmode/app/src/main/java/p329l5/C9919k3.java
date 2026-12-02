package p329l5;

import android.graphics.Bitmap;
import android.os.Build;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p359p0.AbstractC10513V;
import p359p0.C10532h;

/* renamed from: l5.k3 */
/* loaded from: classes3.dex */
public final class C9919k3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C10532h f42345q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9919k3(C10532h c10532h, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42345q = c10532h;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9919k3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9919k3(this.f42345q, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Bitmap bitmap;
        int width;
        int height;
        Bitmap.Config config;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Bitmap m16904n = AbstractC10513V.m16904n(this.f42345q);
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config2 = m16904n.getConfig();
            config = Bitmap.Config.HARDWARE;
            if (config2 == config) {
                bitmap = m16904n.copy(Bitmap.Config.ARGB_8888, false);
                width = m16904n.getWidth() / 12;
                if (width < 1) {
                    width = 1;
                }
                height = m16904n.getHeight() / 12;
                if (height < 1) {
                    height = 1;
                }
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                AbstractC5444k.m9027g(createScaledBitmap, "createScaledBitmap(...)");
                if (bitmap != m16904n && bitmap != createScaledBitmap) {
                    bitmap.recycle();
                }
                return new C10532h(createScaledBitmap);
            }
        }
        bitmap = m16904n;
        width = m16904n.getWidth() / 12;
        if (width < 1) {
        }
        height = m16904n.getHeight() / 12;
        if (height < 1) {
        }
        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, width, height, true);
        AbstractC5444k.m9027g(createScaledBitmap2, "createScaledBitmap(...)");
        if (bitmap != m16904n) {
            bitmap.recycle();
        }
        return new C10532h(createScaledBitmap2);
    }
}
