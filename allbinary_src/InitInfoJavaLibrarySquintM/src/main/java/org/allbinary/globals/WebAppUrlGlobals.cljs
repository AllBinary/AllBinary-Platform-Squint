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
;; package org.allbinary.globals

(ns WebAppUrlGlobals (:require-macros [JR]))

(JR/register 'WebAppUrlGlobals 'UrlGlobalsInterface '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :path nil)
  (JR/fdefault this :isWebappPathSet false)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :isWebappPathSet false)
  this)

(defn jinit_0 [this]
  (UrlGlobalsInterface/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WebAppUrlGlobals)] (jinit_0 o) o))

    
(defn jm_isTestingMode_0 [this]
  (let []
        (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_isTesting_0)))

    
(defn jm_getWebappPath_0 [this]
  (let []
        (JR/fget this :path)))

    
(defn jm_setWebappPath_1 [this p_path]
  (let [ l_path (volatile! p_path)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_path @l_path)
            (JR/fset this :isWebappPathSet true))))
(JR/signature 'WebAppUrlGlobals :jm_setWebappPath_1 "Ljava/lang/String;" 'jm_setWebappPath_1)

    
(defn jm_getTestHtmlPath_0 [this]
  (let []
        (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_getTestHtmlPath_0)))

    
(defn jm_getMainPath_0 [this]
  (let [ l_mainPath (volatile! nil)]
        (vreset! l_mainPath (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_getMainPath_0))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_mainPath))
            (do
            @l_mainPath)
            (if (JR/fget this :isWebappPathSet)
            (do
            (JR/invoke this :jm_getWebappPath_0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Webapp Path is not set")))))))



