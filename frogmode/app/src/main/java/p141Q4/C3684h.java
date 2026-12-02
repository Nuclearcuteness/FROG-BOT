package p141Q4;

import android.app.Activity;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p150R4.C3784H1;
import p159S4.EnumC4170n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p398t7.C11144h;
import p423w7.AbstractC11847d;
import p423w7.C11854k;
import p423w7.InterfaceC11865v;
import p431x7.AbstractC11931t;

/* renamed from: Q4.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C3684h implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f13384m;

    /* renamed from: n */
    public final /* synthetic */ Object f13385n;

    /* renamed from: o */
    public final /* synthetic */ Object f13386o;

    public /* synthetic */ C3684h(Object obj, int i8, Object obj2) {
        this.f13384m = i8;
        this.f13385n = obj;
        this.f13386o = obj2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        String[] names;
        switch (this.f13384m) {
            case 0:
                long elapsedRealtime = SystemClock.elapsedRealtime();
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f13386o;
                Long l8 = (Long) interfaceC5122Z.getValue();
                if (l8 != null) {
                    long longValue = elapsedRealtime - l8.longValue();
                    if (0 <= longValue && longValue <= 3000) {
                        interfaceC5122Z.setValue(null);
                        Activity activity = (Activity) this.f13385n;
                        if (activity != null) {
                            activity.finish();
                        }
                        return C0900B.f3255a;
                    }
                }
                interfaceC5122Z.setValue(Long.valueOf(elapsedRealtime));
                return C0900B.f3255a;
            case 1:
                ((InterfaceC5042c) this.f13385n).mo350c(((C3784H1) this.f13386o).f13693a);
                return C0900B.f3255a;
            case 2:
                ((InterfaceC5042c) this.f13385n).mo350c((EnumC4170n0) this.f13386o);
                return C0900B.f3255a;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AbstractC11847d abstractC11847d = (AbstractC11847d) this.f13386o;
                C11854k c11854k = abstractC11847d.f50143a;
                SerialDescriptor serialDescriptor = (SerialDescriptor) this.f13385n;
                AbstractC11931t.m19162o(serialDescriptor, abstractC11847d);
                int mo15778e = serialDescriptor.mo15778e();
                for (int i8 = 0; i8 < mo15778e; i8++) {
                    List mo15782j = serialDescriptor.mo15782j(i8);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : mo15782j) {
                        if (obj instanceof InterfaceC11865v) {
                            arrayList.add(obj);
                        }
                    }
                    InterfaceC11865v interfaceC11865v = (InterfaceC11865v) AbstractC1147p.m2322h1(arrayList);
                    if (interfaceC11865v != null && (names = interfaceC11865v.names()) != null) {
                        for (String str : names) {
                            String str2 = AbstractC5444k.m9023c(serialDescriptor.mo15776c(), C11144h.f47444f) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                String str3 = "The suggested name '" + str + "' for " + str2 + ' ' + serialDescriptor.mo15779f(i8) + " is already one of the names for " + str2 + ' ' + serialDescriptor.mo15779f(((Number) AbstractC1125G.m2222a0(str, linkedHashMap)).intValue()) + " in " + serialDescriptor;
                                AbstractC5444k.m9028h(str3, "message");
                                throw new C10809e(str3);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i8));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? C1119A.f3913m : linkedHashMap;
        }
    }
}
