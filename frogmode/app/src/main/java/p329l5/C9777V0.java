package p329l5;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C8996A1;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.V0 */
/* loaded from: classes3.dex */
public final class C9777V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Context f41415q;

    /* renamed from: r */
    public Collection f41416r;

    /* renamed from: s */
    public Iterator f41417s;

    /* renamed from: t */
    public int f41418t;

    /* renamed from: u */
    public final /* synthetic */ List f41419u;

    /* renamed from: v */
    public final /* synthetic */ C9181U7 f41420v;

    /* renamed from: w */
    public final /* synthetic */ Context f41421w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f41422x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9777V0(List list, C9181U7 c9181u7, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41419u = list;
        this.f41420v = c9181u7;
        this.f41421w = context;
        this.f41422x = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9777V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9777V0(this.f41419u, this.f41420v, this.f41421w, this.f41422x, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0060 -> B:7:0x0063). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Context context;
        Collection collection;
        Iterator it;
        C9132P2 c9132p2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41418t;
        List list = this.f41419u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List m2295G0 = AbstractC1147p.m2295G0(list);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = m2295G0.iterator();
            context = this.f41421w;
            collection = arrayList;
            it = it2;
            if (it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f41417s;
            collection = this.f41416r;
            context = this.f41415q;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception unused) {
                c9132p2 = null;
            }
            c9132p2 = (C9132P2) obj;
            if (c9132p2 != null) {
                collection.add(c9132p2);
            }
            if (it.hasNext()) {
                Uri uri = (Uri) it.next();
                this.f41415q = context;
                this.f41416r = collection;
                this.f41417s = it;
                this.f41418t = 1;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C8996A1(uri, context, null, null), this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                c9132p2 = (C9132P2) obj;
                if (c9132p2 != null) {
                }
                if (it.hasNext()) {
                    List<C9132P2> list2 = (List) collection;
                    C9181U7 c9181u7 = this.f41420v;
                    c9181u7.f38640b.m15342g(list2);
                    for (C9132P2 c9132p22 : list2) {
                        int i9 = c9132p22.f38350a;
                        C9071I4 c9071i4 = c9181u7.f38641c;
                        if (!c9071i4.m15208g(i9)) {
                            c9071i4.m15215n(c9132p22.f38350a);
                        }
                    }
                    this.f41422x.setValue(list.isEmpty() ? "" : list2.isEmpty() ? "These files could not be opened." : AbstractC0203L.m510k(list2.size(), list.size(), "Added ", " of ", " files to My List."));
                    return C0900B.f3255a;
                }
            }
        }
    }
}
