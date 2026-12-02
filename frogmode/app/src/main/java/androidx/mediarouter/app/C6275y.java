package androidx.mediarouter.app;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0762X;
import p181V1.AbstractC4881d;

/* renamed from: androidx.mediarouter.app.y */
/* loaded from: classes3.dex */
public final class C6275y extends AbstractC0762X {

    /* renamed from: t */
    public final View f25245t;

    /* renamed from: u */
    public final ImageView f25246u;

    /* renamed from: v */
    public final ProgressBar f25247v;

    /* renamed from: w */
    public final TextView f25248w;

    /* renamed from: x */
    public final /* synthetic */ C6276z f25249x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6275y(C6276z c6276z, View view) {
        super(view);
        this.f25249x = c6276z;
        this.f25245t = view;
        this.f25246u = (ImageView) view.findViewById(R.id.mr_picker_route_icon);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_picker_route_progress_bar);
        this.f25247v = progressBar;
        this.f25248w = (TextView) view.findViewById(R.id.mr_picker_route_name);
        AbstractC4881d.m8090X(c6276z.f25256i.f24974t, progressBar);
    }
}
