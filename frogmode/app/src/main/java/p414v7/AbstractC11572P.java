package p414v7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p383r7.C10805a;

/* renamed from: v7.P */
/* loaded from: classes.dex */
public abstract class AbstractC11572P {

    /* renamed from: a */
    public static final SerialDescriptor[] f49192a = new SerialDescriptor[0];

    /* renamed from: b */
    public static final KSerializer[] f49193b = new KSerializer[0];

    /* renamed from: a */
    public static final C11557A m18850a(String str, KSerializer kSerializer) {
        return new C11557A(str, new C11558B(kSerializer));
    }

    /* renamed from: b */
    public static final Set m18851b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        if (serialDescriptor instanceof InterfaceC11602k) {
            return ((InterfaceC11602k) serialDescriptor).mo18399h();
        }
        HashSet hashSet = new HashSet(serialDescriptor.mo15778e());
        int mo15778e = serialDescriptor.mo15778e();
        for (int i8 = 0; i8 < mo15778e; i8++) {
            hashSet.add(serialDescriptor.mo15779f(i8));
        }
        return hashSet;
    }

    /* renamed from: c */
    public static final SerialDescriptor[] m18852c(List list) {
        SerialDescriptor[] serialDescriptorArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? f49192a : serialDescriptorArr;
    }

    /* renamed from: d */
    public static final int m18853d(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        AbstractC5444k.m9028h(serialDescriptorArr, "typeParams");
        int hashCode = (serialDescriptor.mo15775b().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        int mo15778e = serialDescriptor.mo15778e();
        int i8 = 1;
        while (true) {
            int i9 = 0;
            if (!(mo15778e > 0)) {
                break;
            }
            int i10 = mo15778e - 1;
            int i11 = i8 * 31;
            String mo15775b = serialDescriptor.mo15783k(serialDescriptor.mo15778e() - mo15778e).mo15775b();
            if (mo15775b != null) {
                i9 = mo15775b.hashCode();
            }
            i8 = i11 + i9;
            mo15778e = i10;
        }
        int mo15778e2 = serialDescriptor.mo15778e();
        int i12 = 1;
        while (true) {
            if (!(mo15778e2 > 0)) {
                return (((hashCode * 31) + i8) * 31) + i12;
            }
            int i13 = mo15778e2 - 1;
            int i14 = i12 * 31;
            AbstractC8970b mo15776c = serialDescriptor.mo15783k(serialDescriptor.mo15778e() - mo15778e2).mo15776c();
            i12 = i14 + (mo15776c != null ? mo15776c.hashCode() : 0);
            mo15778e2 = i13;
        }
    }

    /* renamed from: e */
    public static final void m18854e(int i8, int i9, SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i10 = (~i8) & i9;
        for (int i11 = 0; i11 < 32; i11++) {
            if ((i10 & 1) != 0) {
                arrayList.add(serialDescriptor.mo15779f(i11));
            }
            i10 >>>= 1;
        }
        String mo15775b = serialDescriptor.mo15775b();
        AbstractC5444k.m9028h(mo15775b, "serialName");
        throw new C10805a(arrayList, arrayList.size() == 1 ? "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + mo15775b + "', but it was missing" : "Fields " + arrayList + " are required for type with serial name '" + mo15775b + "', but they were missing", null);
    }
}
