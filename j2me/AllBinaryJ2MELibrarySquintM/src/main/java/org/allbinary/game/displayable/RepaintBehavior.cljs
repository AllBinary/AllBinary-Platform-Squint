;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.game.displayable

(ns RepaintBehavior (:require-macros [JR]))

(JR/register 'RepaintBehavior nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (RepaintBehavior/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :NAME nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :NAME "RepaintBehavior")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RepaintBehavior)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RepaintBehavior/jstatic_instance)))

    
(defn jm_repaint_1 [this p_canvas]
  (let [ l_canvas (volatile! p_canvas)]
        nil))
(JR/signature 'RepaintBehavior :jm_repaint_1 "Ljavax/microedition/lcdui/Canvas;" 'jm_repaint_1)

    
(defn jm_onChangeRepaint_1 [this p_canvas]
  (let [ l_canvas (volatile! p_canvas) l_features (volatile! nil) l_openGLFeatureFactory (volatile! nil) l_thread (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_openGLFeatureFactory (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0))
        (if (JR/invoke @l_features :jm_isFeature_1 (JR/fget @l_openGLFeatureFactory :OPENGL))
            (do
            (JR/invoke (JR/scall 'DisplayInfoSingleton :jm_getInstance_0) :jm_process_0))
            (do
            (vreset! l_thread (JR/jvm-new java.lang.Thread (RepaintRunnable/jnew_1 @l_canvas) (JR/fget this :NAME)))
            (JR/invoke @l_thread :jm_start_0)))))
(JR/signature 'RepaintBehavior :jm_onChangeRepaint_1 "Ljavax/microedition/lcdui/Canvas;" 'jm_onChangeRepaint_1)



