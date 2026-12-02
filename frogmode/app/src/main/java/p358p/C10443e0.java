package p358p;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.widget.TextView;

/* renamed from: p.e0 */
/* loaded from: classes3.dex */
public final class C10443e0 extends C10440d0 {
    @Override // p358p.C10440d0, p358p.C10446f0
    /* renamed from: a */
    public void mo16731a(StaticLayout.Builder builder, TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic;
        textDirectionHeuristic = textView.getTextDirectionHeuristic();
        builder.setTextDirection(textDirectionHeuristic);
    }

    @Override // p358p.C10446f0
    /* renamed from: b */
    public boolean mo16733b(TextView textView) {
        boolean isHorizontallyScrollable;
        isHorizontallyScrollable = textView.isHorizontallyScrollable();
        return isHorizontallyScrollable;
    }
}
