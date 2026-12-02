package p273f5;

import com.anilili.data.model.Media;
import com.anilili.data.model.MediaPage;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: f5.g */
/* loaded from: classes3.dex */
public final class C7260g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29519q;

    /* renamed from: r */
    public /* synthetic */ Object f29520r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7260g) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7260g c7260g = new C7260g(2, interfaceC2717d);
        c7260g.f29520r = obj;
        return c7260g;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[LOOP:0: B:20:0x007e->B:22:0x0084, LOOP_END] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        Throwable th;
        Object m7903z;
        Throwable m1988a;
        List<Media> items;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29519q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f29520r;
            try {
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f29520r = c5146l02;
                this.f29519q = 1;
                Object m19396f0 = C12221l1.m19396f0(c12221l1, 1, this);
                if (m19396f0 == enumC2975a) {
                    return enumC2975a;
                }
                c5146l0 = c5146l02;
                obj = m19396f0;
            } catch (Throwable th2) {
                c5146l0 = c5146l02;
                th = th2;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                if (m7903z instanceof C0913l) {
                }
                MediaPage mediaPage = (MediaPage) m7903z;
                if (mediaPage != null) {
                }
                if (items == null) {
                }
                List<Media> m2326l1 = AbstractC1147p.m2326l1(items, 8);
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
                while (r8.hasNext()) {
                }
                c5146l0.setValue(arrayList);
                return C0900B.f3255a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5146l0 = (C5146l0) this.f29520r;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th3) {
                th = th3;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                if (m7903z instanceof C0913l) {
                }
                MediaPage mediaPage2 = (MediaPage) m7903z;
                if (mediaPage2 != null) {
                }
                if (items == null) {
                }
                List<Media> m2326l12 = AbstractC1147p.m2326l1(items, 8);
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2326l12, 10));
                while (r8.hasNext()) {
                }
                c5146l0.setValue(arrayList2);
                return C0900B.f3255a;
            }
        }
        m7903z = (MediaPage) obj;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Background picker trending failed", m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        MediaPage mediaPage22 = (MediaPage) m7903z;
        items = mediaPage22 != null ? mediaPage22.getItems() : null;
        if (items == null) {
            items = C1157z.f3959m;
        }
        List<Media> m2326l122 = AbstractC1147p.m2326l1(items, 8);
        ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(m2326l122, 10));
        for (Media media : m2326l122) {
            arrayList22.add(new C7272k(media.getTitle().getPreferred(), media.getId(), media.getCoverImage().getBest()));
        }
        c5146l0.setValue(arrayList22);
        return C0900B.f3255a;
    }
}
