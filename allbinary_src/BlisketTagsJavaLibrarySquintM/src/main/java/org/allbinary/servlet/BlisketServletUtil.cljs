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
;; package org.allbinary.servlet

(ns BlisketServletUtil (:require-macros [JR]))

(JR/register 'BlisketServletUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BlisketServletUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BlisketServletUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BlisketServletUtil/jstatic_instance)))

    
(defn jm_init_1 [this p_request]
  (let [ l_request (volatile! p_request) l_urlGlobals (volatile! nil)]
        (vreset! l_urlGlobals (AppUrlGlobals/jnew_0))
        (JR/invoke @l_urlGlobals :jm_setWebappPath_1 (JR/invoke (JR/invoke @l_request :jm_getServletContext_0) :jm_getRealPath_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)))
        (JR/scall 'URLGLOBALS :jm_init_1 @l_urlGlobals)
        (JR/scall 'WebappClassLoaderInfo :jm_setLoader_1 (JR/invoke (JR/invoke this :jm_getClass_0) :jm_getClassLoader_0))))
(JR/signature 'BlisketServletUtil :jm_init_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_init_1)



