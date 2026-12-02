package p304j$.time.zone;

import java.security.PrivilegedAction;
import java.util.ArrayList;

/* renamed from: j$.time.zone.h */
/* loaded from: classes2.dex */
public final class C8504h implements PrivilegedAction {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f36382a;

    public C8504h(ArrayList arrayList) {
        this.f36382a = arrayList;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        String property = System.getProperty("java.time.zone.DefaultZoneRulesProvider");
        if (property != null) {
            try {
                C8505i c8505i = (C8505i) C8505i.class.cast(Class.forName(property, true, C8505i.class.getClassLoader()).newInstance());
                C8505i.m14397b(c8505i);
                this.f36382a.add(c8505i);
                return null;
            } catch (Exception e3) {
                throw new Error(e3);
            }
        }
        C8505i.m14397b(new C8505i());
        return null;
    }
}
