package p009B0;

import android.view.MotionEvent;
import java.util.List;
import p095L.C2770w;

/* renamed from: B0.j */
/* loaded from: classes.dex */
public final class C0293j {

    /* renamed from: a */
    public final Object f953a;

    /* renamed from: b */
    public final C0287d f954b;

    /* renamed from: c */
    public final int f955c;

    /* renamed from: d */
    public int f956d;

    public C0293j(List list, C0287d c0287d) {
        this.f953a = list;
        this.f954b = c0287d;
        MotionEvent m688a = m688a();
        int i8 = 0;
        this.f955c = m688a != null ? m688a.getButtonState() : 0;
        MotionEvent m688a2 = m688a();
        if (m688a2 != null) {
            m688a2.getMetaState();
        }
        MotionEvent m688a3 = m688a();
        if (m688a3 != null) {
            int actionMasked = m688a3.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 8:
                                i8 = 6;
                                break;
                            case 9:
                                i8 = 4;
                                break;
                            case 10:
                                i8 = 5;
                                break;
                        }
                    }
                    i8 = 3;
                }
                i8 = 2;
            }
            i8 = 1;
        } else {
            int size = list.size();
            while (i8 < size) {
                C0305v c0305v = (C0305v) list.get(i8);
                if (AbstractC0277H.m599d(c0305v)) {
                    i8 = 2;
                } else if (AbstractC0277H.m597b(c0305v)) {
                    i8 = 1;
                } else {
                    i8++;
                }
            }
            i8 = 3;
        }
        this.f956d = i8;
    }

    /* renamed from: a */
    public final MotionEvent m688a() {
        C0287d c0287d = this.f954b;
        if (c0287d != null) {
            return ((C2770w) c0287d.f936c).m5060t();
        }
        return null;
    }
}
