package p091K4;

import com.anilili.data.model.GqlViewerOptionsResponse;
import com.anilili.data.model.ViewerOptions;
import com.anilili.data.model.ViewerOptionsData;
import com.anilili.data.model.ViewerWithOptions;
import java.util.LinkedHashMap;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p423w7.C11869z;
import p446z4.C12438e;

/* renamed from: K4.b1 */
/* loaded from: classes3.dex */
public final class C2365b1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8505q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f8506r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2365b1(C2379c1 c2379c1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8506r = c2379c1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2365b1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2365b1(this.f8506r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        ViewerWithOptions viewer;
        ViewerOptions options;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8505q;
        C2379c1 c2379c1 = this.f8506r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12438e c12438e = C12438e.f52436a;
            if (C12438e.m19668c() == null) {
                return null;
            }
            C11869z c11869z = new C11869z(new LinkedHashMap());
            this.f8505q = 1;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k("query {\n  Viewer { options { displayAdultContent } }\n}", c11869z, true, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        ViewerOptionsData data = ((GqlViewerOptionsResponse) c2379c1.f8575b.m19038b((String) obj, GqlViewerOptionsResponse.Companion.serializer())).getData();
        if (data == null || (viewer = data.getViewer()) == null || (options = viewer.getOptions()) == null) {
            return null;
        }
        return Boolean.valueOf(options.getDisplayAdultContent());
    }
}
