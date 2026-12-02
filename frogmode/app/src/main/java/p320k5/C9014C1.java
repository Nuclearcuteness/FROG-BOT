package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import p041E6.C0900B;
import p050F6.C1157z;
import p186V6.InterfaceC5040a;

/* renamed from: k5.C1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9014C1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f37738m;

    /* renamed from: n */
    public final /* synthetic */ C9193W1 f37739n;

    public /* synthetic */ C9014C1(C9193W1 c9193w1, int i8) {
        this.f37738m = i8;
        this.f37739n = c9193w1;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        List list;
        List list2;
        List list3;
        List list4;
        switch (this.f37738m) {
            case 0:
                C9193W1 c9193w1 = this.f37739n;
                C9199W7 m15347o = c9193w1.m15347o();
                if (m15347o != null && (list = m15347o.f38775a) != null) {
                    if (list.isEmpty()) {
                        list = null;
                    }
                    if (list != null) {
                    }
                }
                break;
            case 1:
                C9193W1 c9193w12 = this.f37739n;
                C9199W7 m15347o2 = c9193w12.m15347o();
                if (m15347o2 != null && (list2 = m15347o2.f38776b) != null) {
                    if (list2.isEmpty()) {
                        list2 = null;
                    }
                    if (list2 != null) {
                    }
                }
                break;
            case 2:
                C9193W1 c9193w13 = this.f37739n;
                C9199W7 m15347o3 = c9193w13.m15347o();
                if (m15347o3 != null && (list3 = m15347o3.f38777c) != null) {
                    if (list3.isEmpty()) {
                        list3 = null;
                    }
                    if (list3 != null) {
                    }
                }
                break;
            case 3:
                C9193W1 c9193w14 = this.f37739n;
                C9199W7 m15347o4 = c9193w14.m15347o();
                if (m15347o4 != null && (list4 = m15347o4.f38778d) != null) {
                    if (list4.isEmpty()) {
                        list4 = null;
                    }
                    if (list4 != null) {
                    }
                }
                break;
            case 4:
                C9193W1 c9193w15 = this.f37739n;
                int ordinal = c9193w15.f38727a.ordinal();
                if (ordinal != 4) {
                    Collection collection = C1157z.f3959m;
                    if (ordinal != 5) {
                        C9199W7 m15347o5 = c9193w15.m15347o();
                        Collection collection2 = m15347o5 != null ? m15347o5.f38776b : null;
                        if (collection2 != null) {
                            collection = collection2;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : collection) {
                            if (!((C9132P2) obj).f38368s) {
                                arrayList.add(obj);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj2 = arrayList.get(i8);
                            i8++;
                            if (hashSet.add(Integer.valueOf(((C9132P2) obj2).f38350a))) {
                                arrayList2.add(obj2);
                            }
                        }
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 5:
                this.f37739n.m15353w(true);
                break;
            default:
                this.f37739n.m15353w(true);
                break;
        }
        return C0900B.f3255a;
    }
}
