package androidx.mediarouter.app;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0762X;
import p181V1.AbstractC4881d;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.G */
/* loaded from: classes3.dex */
public final class C6240G extends AbstractC0762X {

    /* renamed from: t */
    public final View f24995t;

    /* renamed from: u */
    public final ImageView f24996u;

    /* renamed from: v */
    public final ProgressBar f24997v;

    /* renamed from: w */
    public final TextView f24998w;

    /* renamed from: x */
    public final float f24999x;

    /* renamed from: y */
    public C12066A f25000y;

    /* renamed from: z */
    public final /* synthetic */ C6245L f25001z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6240G(C6245L c6245l, View view) {
        super(view);
        this.f25001z = c6245l;
        this.f24995t = view;
        this.f24996u = (ImageView) view.findViewById(R.id.mr_cast_group_icon);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_group_progress_bar);
        this.f24997v = progressBar;
        this.f24998w = (TextView) view.findViewById(R.id.mr_cast_group_name);
        this.f24999x = AbstractC4881d.m8119y(c6245l.f25027l.f25080z);
        AbstractC4881d.m8090X(c6245l.f25027l.f25080z, progressBar);
    }
}
