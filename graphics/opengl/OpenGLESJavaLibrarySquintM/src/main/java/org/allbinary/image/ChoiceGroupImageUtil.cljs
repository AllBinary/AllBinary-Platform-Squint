;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.image

(ns ChoiceGroupImageUtil (:require-macros [JR]))

(JR/register 'ChoiceGroupImageUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ChoiceGroupImageUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ChoiceGroupImageUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ChoiceGroupImageUtil/jstatic_instance)))

    
(defn jm_init_0 [this]
  (let [ l_features (volatile! nil) l_choiceGroupFactory (volatile! nil) l_imageArray (volatile! nil) l_preResourceImageUtil (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_choiceGroupFactory (JR/scall 'ChoiceGroupImageFactory :jm_getInstance_0))
        (vreset! l_imageArray (JR/invoke @l_choiceGroupFactory :jm_getImageArray_0))
        (if (JR/invoke @l_features :jm_isDefault_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))
            (do
            (vreset! l_preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
            (vreset! l_size (JR/alen @l_imageArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/aset* @l_imageArray @l_index (JR/invoke @l_preResourceImageUtil :jm_encapsulate_1 (JR/aget* @l_imageArray @l_index)))))
            (JR/invoke @l_choiceGroupFactory :jm_init_1 @l_imageArray)))))

    
(defn jm_update_1_oLjavax_microedition_khronos_opengles_GL_ [this p_gl]
  (let [ l_gl (volatile! p_gl) l_features (volatile! nil) l_choiceGroupFactory (volatile! nil) l_imageArray (volatile! nil) l_preResourceImageUtil (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_choiceGroupFactory (JR/scall 'ChoiceGroupImageFactory :jm_getInstance_0))
        (vreset! l_imageArray (JR/invoke @l_choiceGroupFactory :jm_getImageArray_0))
        (if (JR/invoke @l_features :jm_isDefault_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))
            (do
            (vreset! l_preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
            (vreset! l_size (JR/alen @l_imageArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_preResourceImageUtil :jm_updateGL_2 @l_gl (JR/aget* @l_imageArray @l_index))))))
        (JR/invoke @l_choiceGroupFactory :jm_init_1 @l_imageArray)))
(JR/signature 'ChoiceGroupImageUtil :jm_update_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_update_1_oLjavax_microedition_khronos_opengles_GL_)

(declare jm_update_1_oLjavax_microedition_khronos_opengles_GL_ jm_update_1_oLjavax_microedition_lcdui_Graphics_)
(defn jm_update_1 [& jargs]
  (JR/overload "jm_update_1" [["Ljavax/microedition/khronos/opengles/GL;" jm_update_1_oLjavax_microedition_khronos_opengles_GL_]["Ljavax/microedition/lcdui/Graphics;" jm_update_1_oLjavax_microedition_lcdui_Graphics_]] (rest jargs) jargs))

    
(defn jm_update_1_oLjavax_microedition_lcdui_Graphics_ [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_features (volatile! nil) l_choiceGroupFactory (volatile! nil) l_imageArray (volatile! nil) l_preResourceImageUtil (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_features (JR/scall 'Features :jm_getInstance_0))
        (vreset! l_choiceGroupFactory (JR/scall 'ChoiceGroupImageFactory :jm_getInstance_0))
        (vreset! l_imageArray (JR/invoke @l_choiceGroupFactory :jm_getImageArray_0))
        (if (JR/invoke @l_features :jm_isDefault_1 (JR/fget (JR/scall 'OpenGLFeatureFactory :jm_getInstance_0) :OPENGL))
            (do
            (vreset! l_preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
            (vreset! l_size (JR/alen @l_imageArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_preResourceImageUtil :jm_update_2 @l_graphics (JR/aget* @l_imageArray @l_index))))))
        (JR/invoke @l_choiceGroupFactory :jm_init_1 @l_imageArray)))
(JR/signature 'ChoiceGroupImageUtil :jm_update_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_update_1_oLjavax_microedition_lcdui_Graphics_)



