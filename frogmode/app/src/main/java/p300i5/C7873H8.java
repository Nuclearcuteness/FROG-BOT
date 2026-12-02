package p300i5;

import com.anilili.data.model.Media;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: i5.H8 */
/* loaded from: classes3.dex */
public final class C7873H8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32431q;

    /* renamed from: r */
    public final /* synthetic */ C7893J8 f32432r;

    /* renamed from: s */
    public final /* synthetic */ int f32433s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7873H8(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f32432r = c7893j8;
        this.f32433s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7873H8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7873H8(this.f32433s, interfaceC2717d, this.f32432r);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7873H8 c7873h8;
        C12221l1 c12221l1;
        int i8;
        Exception exc;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f32431q;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            try {
                c12221l1 = this.f32432r.f32585b;
                i8 = this.f32433s;
                this.f32431q = 1;
                c7873h8 = this;
            } catch (Exception e3) {
                e = e3;
                c7873h8 = this;
                exc = e;
                if (exc instanceof CancellationException) {
                }
            }
            try {
                obj = C12221l1.m19395f(c12221l1, i8, false, null, c7873h8, 6);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } catch (Exception e8) {
                e = e8;
                exc = e;
                if (exc instanceof CancellationException) {
                }
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                AbstractC4759u.m7881Y(obj);
                c7873h8 = this;
            } catch (Exception e9) {
                exc = e9;
                c7873h8 = this;
                if (exc instanceof CancellationException) {
                    throw exc;
                }
                C3057n0.f11008a.m5419t("Watch title metadata unavailable id=" + c7873h8.f32433s, exc);
                return null;
            }
        }
        return (Media) obj;
    }
}
