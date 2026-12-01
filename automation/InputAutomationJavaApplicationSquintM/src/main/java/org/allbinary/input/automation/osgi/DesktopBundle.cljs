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
;; package org.allbinary.input.automation.osgi

(ns DesktopBundle (:require-macros [JR]))

(JR/register 'DesktopBundle nil '[])

(def jsv_DESKTOP_SYMBOLIC_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DESKTOP_SYMBOLIC_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_DESKTOP_SYMBOLIC_NAME)
(defn jstatic_set_DESKTOP_SYMBOLIC_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DESKTOP_SYMBOLIC_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DESKTOP_SYMBOLIC_NAME "org.knopflerfish.bundle.desktop")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :bundle nil)
  this)

    
(defn jinit_0 [this]
  (let [ l_bundleContext (volatile! nil) l_textJDialog (volatile! nil) l_bundleArray (volatile! nil) l_bundle (volatile! nil) l_symbolicName (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_bundleContext (JR/scall 'InputAutomationBundleActivator :jm_getBundleContext_0))
        (if (some? @l_bundleContext)
            (do
            (vreset! l_bundleArray (JR/invoke @l_bundleContext :jm_getBundles_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_bundleArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_bundle (JR/aget* @l_bundleArray @l_index))
                (vreset! l_symbolicName (JR/invoke @l_bundle :jm_getSymbolicName_0))
                (if (== (JR/invoke @l_symbolicName :jm_compareTo_1 (DesktopBundle/jstatic_DESKTOP_SYMBOLIC_NAME)) 0)
                    (do
                    (JR/fset this :bundle @l_bundle))))))
            (do
            (vreset! l_textJDialog (BasicTextJDialog/jnew_1 "BundlContext is Null"))
            (JR/invoke @l_textJDialog :jm_setVisible_1 true))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DesktopBundle)] (jinit_0 o) o))

    
(defn jm_start_0 [this]
  (let []
        (JR/invoke (JR/fget this :bundle) :jm_start_0)))



