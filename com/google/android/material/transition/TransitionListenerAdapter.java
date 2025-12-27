package com.google.android.material.transition;

import androidx.transition.Transition;
import androidx.transition.Transition.TransitionListener;

abstract class TransitionListenerAdapter implements TransitionListener {
    TransitionListenerAdapter() {
    }

    public void onTransitionCancel(Transition transition) {
    }

    public void onTransitionEnd(Transition transition) {
    }

    public void onTransitionPause(Transition transition) {
    }

    public void onTransitionResume(Transition transition) {
    }

    public void onTransitionStart(Transition transition) {
    }
}