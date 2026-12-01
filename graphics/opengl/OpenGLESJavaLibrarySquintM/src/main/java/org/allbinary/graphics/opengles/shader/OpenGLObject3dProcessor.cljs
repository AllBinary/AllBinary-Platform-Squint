;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles.shader

(ns OpenGLObject3dProcessor (:require-macros [JR]))

(JR/register 'OpenGLObject3dProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLObject3dProcessor)] (jinit_0 o) o))

    
(defn jm_process_2 [this p_gl p_object3d]
  (let [ l_gl (volatile! p_gl) l_object3d (volatile! p_object3d)]
        nil))
(JR/signature 'OpenGLObject3dProcessor :jm_process_2 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/Object;" 'jm_process_2)

    
(defn jm_process_3 [this p_gl p_object3d p_index]
  (let [ l_gl (volatile! p_gl) l_object3d (volatile! p_object3d) l_index (volatile! p_index)]
        nil))
(JR/signature 'OpenGLObject3dProcessor :jm_process_3 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/Object;I" 'jm_process_3)



