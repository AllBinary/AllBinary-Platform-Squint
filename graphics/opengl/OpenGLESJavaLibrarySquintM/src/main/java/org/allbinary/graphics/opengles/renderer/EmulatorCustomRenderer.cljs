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
;; package org.allbinary.graphics.opengles.renderer

(ns EmulatorCustomRenderer (:require-macros [JR]))

(JR/register 'EmulatorCustomRenderer nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :renderStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :renderStrings (JR/scall 'RendererStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'EmulatorCustomRenderer)] (jinit_0 o) o))

    
(defn jm_onSurfaceCreated_2 [this p_gl p_eglConfig]
  (let [ l_gl (volatile! p_gl) l_eglConfig (volatile! p_eglConfig) l_initEmulatorFactory (volatile! nil) l_WAIT_FOR_EMULATOR (volatile! nil) l_e (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :renderStrings) :ON_SURFACE_CREATED))
        (vreset! l_initEmulatorFactory (JR/scall 'InitEmulatorFactory :jm_getInstance_0))
        (if (not (JR/invoke @l_initEmulatorFactory :jm_isInitEmulator_0))
            (do
            (try (do
                (vreset! l_WAIT_FOR_EMULATOR "Waiting on Emulator Initialization")
                (JR/jwhile false false (not (JR/invoke @l_initEmulatorFactory :jm_isInitEmulator_0))
                    (JR/scall 'PreLogUtil :jm_put_3 @l_WAIT_FOR_EMULATOR this (JR/fget (JR/fget this :renderStrings) :ON_SURFACE_CREATED))
                    (java.lang.Thread/sleep 180)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :renderStrings) :ON_SURFACE_CREATED) @l_e)) :else (throw jt)))))))))
(JR/signature 'EmulatorCustomRenderer :jm_onSurfaceCreated_2 "Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;" 'jm_onSurfaceCreated_2)



