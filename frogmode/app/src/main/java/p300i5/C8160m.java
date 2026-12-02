package p300i5;

import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p050F6.C1120B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p449z7.C12469C;
import p449z7.C12470D;

/* renamed from: i5.m */
/* loaded from: classes3.dex */
public final class C8160m implements InterfaceC8180o {

    /* renamed from: a */
    public static final C8160m f34781a = new C8160m();

    /* renamed from: b */
    public static final C8160m f34782b = new C8160m();

    /* renamed from: c */
    public static final C8160m f34783c = new C8160m();

    /* renamed from: b */
    public static ArrayList m13773b(List list) {
        AbstractC5444k.m9028h(list, "tracks");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SubtitleItem subtitleItem = (SubtitleItem) obj;
            if (AbstractC7056w.m12391I0(subtitleItem.getUrl(), "http://", true) || AbstractC7056w.m12391I0(subtitleItem.getUrl(), "https://", true)) {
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
            if (hashSet.add(((SubtitleItem) obj2).getUrl())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m13774a(C12470D c12470d, List list, String str, long j8, AbstractC3097c abstractC3097c) {
        C7948P5 c7948p5;
        int i8;
        if (abstractC3097c instanceof C7948P5) {
            c7948p5 = (C7948P5) abstractC3097c;
            int i9 = c7948p5.f33187r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7948p5.f33187r = i9 - Integer.MIN_VALUE;
                Object obj = c7948p5.f33185p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c7948p5.f33187r;
                C1120B c1120b = C1120B.f3914m;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ArrayList m13773b = m13773b(list);
                    if (!m13773b.isEmpty()) {
                        C12469C m19709a = c12470d.m19709a();
                        m19709a.m19705a(j8, TimeUnit.MILLISECONDS);
                        C7974S5 c7974s5 = new C7974S5(m13773b, str, new C12470D(m19709a), null);
                        c7948p5.f33187r = 1;
                        obj = AbstractC7635F.m13218J(j8, c7974s5, c7948p5);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                Set set = (Set) obj;
                return set != null ? c1120b : set;
            }
        }
        c7948p5 = new C7948P5(this, abstractC3097c);
        Object obj2 = c7948p5.f33185p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7948p5.f33187r;
        C1120B c1120b2 = C1120B.f3914m;
        if (i8 != 0) {
        }
        Set set2 = (Set) obj2;
        if (set2 != null) {
        }
    }
}
