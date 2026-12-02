package p167T4;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p357o7.C10363e;
import p359p0.C10532h;

/* renamed from: T4.f0 */
/* loaded from: classes3.dex */
public final class C4562f0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f17689q;

    /* renamed from: r */
    public Object f17690r;

    /* renamed from: s */
    public Bitmap f17691s;

    /* renamed from: t */
    public int f17692t;

    /* renamed from: u */
    public final /* synthetic */ boolean f17693u;

    /* renamed from: v */
    public final /* synthetic */ Activity f17694v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f17695w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4562f0(boolean z8, Activity activity, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17693u = z8;
        this.f17694v = activity;
        this.f17695w = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4562f0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4562f0(this.f17693u, this.f17694v, this.f17695w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Activity activity;
        View view;
        Bitmap bitmap;
        Bitmap bitmap2;
        View view2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17692t;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f17695w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f17693u || (activity = this.f17694v) == null || Build.VERSION.SDK_INT < 26) {
                interfaceC5122Z.setValue(null);
                return c0900b;
            }
            Window window = activity.getWindow();
            View decorView = window.getDecorView();
            AbstractC5444k.m9027g(decorView, "getDecorView(...)");
            if (decorView.getWidth() > 0 && decorView.getHeight() > 0) {
                int width = decorView.getWidth() / 4;
                if (width < 1) {
                    width = 1;
                }
                int height = decorView.getHeight() / 4;
                if (height < 1) {
                    height = 1;
                }
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                AbstractC5444k.m9027g(createBitmap, "createBitmap(...)");
                this.f17689q = window;
                this.f17690r = decorView;
                this.f17691s = createBitmap;
                this.f17692t = 1;
                C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(this));
                c7691l.m13310u();
                PixelCopy.request(window, createBitmap, new PixelCopyOnPixelCopyFinishedListenerC4560e0(c7691l), new Handler(Looper.getMainLooper()));
                obj = c7691l.m13309t();
                if (obj != enumC2975a) {
                    view = decorView;
                    bitmap = createBitmap;
                }
                return enumC2975a;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap2 = (Bitmap) this.f17690r;
            view2 = (View) this.f17689q;
            AbstractC4759u.m7881Y(obj);
            int[] iArr = new int[2];
            view2.getLocationOnScreen(iArr);
            interfaceC5122Z.setValue(new C4556c0(new C10532h(bitmap2), AbstractC3489c.m6465j(iArr[0], iArr[1]), AbstractC3487a.m6332g(view2.getWidth(), view2.getHeight())));
            return c0900b;
        }
        bitmap = this.f17691s;
        view = (View) this.f17690r;
        AbstractC4759u.m7881Y(obj);
        if (((Number) obj).intValue() == 0) {
            C10363e c10363e = AbstractC7655P.f31475a;
            C4558d0 c4558d0 = new C4558d0(bitmap, null);
            this.f17689q = view;
            this.f17690r = bitmap;
            this.f17691s = null;
            this.f17692t = 2;
            if (AbstractC7635F.m13216H(c10363e, c4558d0, this) != enumC2975a) {
                bitmap2 = bitmap;
                view2 = view;
                int[] iArr2 = new int[2];
                view2.getLocationOnScreen(iArr2);
                interfaceC5122Z.setValue(new C4556c0(new C10532h(bitmap2), AbstractC3489c.m6465j(iArr2[0], iArr2[1]), AbstractC3487a.m6332g(view2.getWidth(), view2.getHeight())));
            }
            return enumC2975a;
        }
        return c0900b;
    }
}
