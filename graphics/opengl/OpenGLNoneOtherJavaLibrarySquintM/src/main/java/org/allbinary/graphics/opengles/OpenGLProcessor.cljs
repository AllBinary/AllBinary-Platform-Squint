;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

(ns OpenGLProcessor (:require-macros [JR]))

(JR/register 'OpenGLProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLProcessor)] (jinit_0 o) o))

    
(defn jm_process_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        nil))
(JR/signature 'OpenGLProcessor :jm_process_1 "Ljavax/microedition/khronos/opengles/GL10;" 'jm_process_1)



