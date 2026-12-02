package p125O4;

import com.anilili.data.model.EpisodeItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p150R4.C3837V;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;

/* renamed from: O4.o */
/* loaded from: classes.dex */
public final /* synthetic */ class C3423o implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f12378m;

    /* renamed from: n */
    public final /* synthetic */ int f12379n;

    /* renamed from: o */
    public final /* synthetic */ Collection f12380o;

    /* renamed from: p */
    public final /* synthetic */ Object f12381p;

    public /* synthetic */ C3423o(Collection collection, int i8, Object obj, int i9) {
        this.f12378m = i9;
        this.f12380o = collection;
        this.f12379n = i8;
        this.f12381p = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2 = this.f12381p;
        int i8 = this.f12379n;
        int i9 = 0;
        Collection collection = this.f12380o;
        switch (this.f12378m) {
            case 0:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "it");
                C3467y0 c3467y0 = C3467y0.f12539a;
                return Boolean.valueOf(((Set) collection).contains(C3467y0.m6264o((String) obj2, i8, episodeItem.getDisplayNumber())));
            default:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                AbstractC5444k.m9028h(abstractC1006T, "$this$layout");
                ArrayList arrayList = (ArrayList) collection;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList.get(i10);
                    i10++;
                    AbstractC1006T.m2113i(abstractC1006T, (AbstractC1007U) obj3, 0, 0, new C3837V(i8, (InterfaceC5113U0) obj2, i9), 4);
                }
                return C0900B.f3255a;
        }
    }
}
