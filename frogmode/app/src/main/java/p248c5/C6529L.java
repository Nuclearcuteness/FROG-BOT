package p248c5;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p437y4.C12221l1;

/* renamed from: c5.L */
/* loaded from: classes3.dex */
public final class C6529L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26369q;

    /* renamed from: r */
    public /* synthetic */ int f26370r;

    /* renamed from: s */
    public final /* synthetic */ ArrayList f26371s;

    /* renamed from: t */
    public final /* synthetic */ C6532O f26372t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6529L(ArrayList arrayList, C6532O c6532o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26371s = arrayList;
        this.f26372t = c6532o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6529L) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6529L c6529l = new C6529L(this.f26371s, this.f26372t, interfaceC2717d);
        c6529l.f26370r = ((Number) obj).intValue();
        return c6529l;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003c  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        List list;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26369q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list2 = (List) AbstractC1147p.m2302N0(this.f26370r - 1, this.f26371s);
            if (list2 == null) {
                list = null;
                return list != null ? C1157z.f3959m : list;
            }
            this.f26369q = 1;
            Set set = C12221l1.f51585q;
            obj = this.f26372t.f26379c.m19405C(list2, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        list = (List) obj;
        if (list != null) {
        }
    }
}
