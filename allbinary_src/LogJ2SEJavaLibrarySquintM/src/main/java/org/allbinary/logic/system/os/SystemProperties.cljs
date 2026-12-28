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
;; package org.allbinary.logic.system.os

(ns SystemProperties (:require-macros [JR]))

(JR/register 'SystemProperties nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SystemProperties/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :OS_NAME nil)
  (JR/fdefault this :OS_ARCH nil)
  (JR/fdefault this :OS_VERSION nil)
  (JR/fdefault this :USER_HOME nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :OS_NAME "os.name")
    (JR/fset this :OS_ARCH "os.arch")
    (JR/fset this :OS_VERSION "os.version")
    (JR/fset this :USER_HOME "user.home")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SystemProperties/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SystemProperties)] (jinit_0 o) o))

    
(defn jm_getName_0 [this]
  (let []
        (java.lang.System/getProperty (JR/fget this :OS_NAME))))

    
(defn jm_getArch_0 [this]
  (let []
        (java.lang.System/getProperty (JR/fget this :OS_ARCH))))

    
(defn jm_getVersion_0 [this]
  (let []
        (java.lang.System/getProperty (JR/fget this :OS_VERSION))))

    
(defn jm_getUserHomePath_0 [this]
  (let []
        (java.lang.System/getProperty (JR/fget this :USER_HOME))))

    
(defn jm_getJavaHome_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "java.java.home")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getJavaHome()" @l_e)
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))) :else (throw jt))))))))

    
(defn jm_getTempDir_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "java.io.tmpdir")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getTempDir()" @l_e)
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))) :else (throw jt))))))))

    
(defn jm_getLibraryPath_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "java.library.path")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getLibraryPath()" @l_e)
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))) :else (throw jt))))))))

    
(defn jm_getClassPath_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "java.class.path")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getClassPath()" @l_e)
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))) :else (throw jt))))))))

    
(defn jm_getUserHome_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "user.home")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getUserHome()" @l_e)
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))) :else (throw jt))))))))

    
(defn jm_getUserDir_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (java.lang.System/getProperty "user.dir")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getUserDir()" @l_e)
            (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))) :else (throw jt))))))))

    
(defn jm_printUsage_1 [this p_anyType]
  (let [ l_anyType p_anyType]
        (JR/println* (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Usage: java -cp ") :jm_append_1 (JR/invoke this :jm_getClassPath_0)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/class-name l_anyType))))))
(JR/signature 'SystemProperties :jm_printUsage_1 "Ljava/lang/Object;" 'jm_printUsage_1)



