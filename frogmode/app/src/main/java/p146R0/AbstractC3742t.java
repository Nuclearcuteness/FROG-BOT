package p146R0;

import android.graphics.text.LineBreakConfig;
import android.text.StaticLayout;

/* renamed from: R0.t */
/* loaded from: classes.dex */
public abstract class AbstractC3742t {
    /* renamed from: a */
    public static final boolean m6966a(StaticLayout staticLayout) {
        boolean isFallbackLineSpacingEnabled;
        isFallbackLineSpacingEnabled = staticLayout.isFallbackLineSpacingEnabled();
        return isFallbackLineSpacingEnabled;
    }

    /* renamed from: b */
    public static final void m6967b(StaticLayout.Builder builder, int i8, int i9) {
        LineBreakConfig.Builder lineBreakStyle;
        LineBreakConfig.Builder lineBreakWordStyle;
        LineBreakConfig build;
        lineBreakStyle = AbstractC3725c.m6893a().setLineBreakStyle(i8);
        lineBreakWordStyle = lineBreakStyle.setLineBreakWordStyle(i9);
        build = lineBreakWordStyle.build();
        builder.setLineBreakConfig(build);
    }
}
