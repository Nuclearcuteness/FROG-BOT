package p300i5;

import com.anilili.data.model.SourceVariant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p100L4.C2792A;
import p100L4.EnumC2884d2;
import p195W6.AbstractC5444k;
import p437y4.C12263z1;

/* renamed from: i5.M5 */
/* loaded from: classes3.dex */
public abstract class AbstractC7920M5 {

    /* renamed from: a */
    public static final String f32873a;

    static {
        C2792A c2792a = EnumC2884d2.f10362p;
        f32873a = "English";
    }

    /* renamed from: a */
    public static final boolean m13545a(List list, Map map) {
        AbstractC5444k.m9028h(map, "capabilities");
        List<C7994U7> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (C7994U7 c7994u7 : list2) {
                C7910L5 c7910l5 = (C7910L5) map.get(new C0911j(c7994u7.f33519a, c7994u7.f33523e));
                if (c7910l5 == null || !c7910l5.f32790e) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final boolean m13546b(String str, SourceVariant sourceVariant, Map map) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourceVariant, "variant");
        AbstractC5444k.m9028h(map, "capabilities");
        C7910L5 c7910l5 = (C7910L5) map.get(new C0911j(str, sourceVariant));
        if (c7910l5 == null) {
            c7910l5 = new C7910L5();
        }
        if (c7910l5.f32790e) {
            return c7910l5.f32788c;
        }
        C12263z1 c12263z1 = C12263z1.f51811a;
        return C12263z1.m19484l(str);
    }

    /* renamed from: c */
    public static final ArrayList m13547c(Collection collection, Set set) {
        AbstractC5444k.m9028h(set, "preferred");
        List m2295G0 = AbstractC1147p.m2295G0(collection);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m2295G0) {
            String str = (String) obj;
            if (set.isEmpty() || set.contains(str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
