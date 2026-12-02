package p137Q0;

import java.util.ArrayList;
import java.util.List;
import p129P.AbstractC3487a;

/* renamed from: Q0.g */
/* loaded from: classes.dex */
public abstract class AbstractC3626g {

    /* renamed from: a */
    public static final C3625f f13151a = new C3625f("", null, 6);

    /* renamed from: a */
    public static final ArrayList m6747a(int i8, int i9, List list) {
        if (i8 > i9) {
            throw new IllegalArgumentException(("start (" + i8 + ") should be less than or equal to end (" + i9 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            C3623d c3623d = (C3623d) obj;
            if (m6749c(i8, i9, c3623d.f13144b, c3623d.f13145c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            C3623d c3623d2 = (C3623d) arrayList.get(i11);
            arrayList2.add(new C3623d(c3623d2.f13143a, Math.max(i8, c3623d2.f13144b) - i8, Math.min(i9, c3623d2.f13145c) - i8, c3623d2.f13146d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* renamed from: b */
    public static final List m6748b(C3625f c3625f, int i8, int i9) {
        List list;
        if (i8 == i9 || (list = c3625f.f13148n) == null) {
            return null;
        }
        if (i8 == 0 && i9 >= c3625f.f13147m.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            C3623d c3623d = (C3623d) obj;
            if (m6749c(i8, i9, c3623d.f13144b, c3623d.f13145c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            C3623d c3623d2 = (C3623d) arrayList.get(i11);
            arrayList2.add(new C3623d(c3623d2.f13143a, AbstractC3487a.m6301E(c3623d2.f13144b, i8, i9) - i8, AbstractC3487a.m6301E(c3623d2.f13145c, i8, i9) - i8));
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if ((r6 == r7) == (r4 == r5)) goto L28;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m6749c(int i8, int i9, int i10, int i11) {
        if (Math.max(i8, i10) >= Math.min(i9, i11)) {
            if (i8 <= i10 && i11 <= i9) {
                if (i9 == i11) {
                }
            }
            if (i10 <= i8 && i9 <= i11) {
                if (i11 == i9) {
                    if ((i8 == i9) == (i10 == i11)) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
