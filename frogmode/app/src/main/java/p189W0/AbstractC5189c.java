package p189W0;

import android.view.inputmethod.CursorAnchorInfo;
import p137Q0.C3613I;
import p137Q0.C3634o;
import p350o0.C10334d;

/* renamed from: W0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC5189c {
    /* renamed from: a */
    public static final CursorAnchorInfo.Builder m8674a(CursorAnchorInfo.Builder builder, C3613I c3613i, C10334d c10334d) {
        int m6756c;
        C3634o c3634o;
        int m6756c2;
        if (!c10334d.m16545f() && (m6756c = c3613i.f13106b.m6756c(c10334d.f44136b)) <= (m6756c2 = (c3634o = c3613i.f13106b).m6756c(c10334d.f44138d))) {
            while (true) {
                builder.addVisibleLineBounds(c3613i.m6704g(m6756c), c3634o.m6757d(m6756c), c3613i.m6705h(m6756c), c3634o.m6755b(m6756c));
                if (m6756c == m6756c2) {
                    break;
                }
                m6756c++;
            }
        }
        return builder;
    }
}
