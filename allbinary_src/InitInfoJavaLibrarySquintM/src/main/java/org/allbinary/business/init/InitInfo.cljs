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
;; package org.allbinary.business.init

(ns InitInfo (:require-macros [JR]))

(JR/register 'InitInfo nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InitInfo/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :TESTING nil)
  (JR/fdefault this :MAINPATH nil)
  (JR/fdefault this :TESTHTMLPATH nil)
  (JR/fdefault this :testing nil)
  (JR/fdefault this :mainPath nil)
  (JR/fdefault this :testHtmlPath nil)
  (JR/fdefault this :hasRead false)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :TESTING "TESTING")
    (JR/fset this :MAINPATH "MAINPATH")
    (JR/fset this :TESTHTMLPATH "TESTHTMLPATH")
    (JR/fset this :testing nil)
    (JR/fset this :mainPath nil)
    (JR/fset this :testHtmlPath nil)
    (JR/fset this :hasRead false)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InitInfo/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InitInfo)] (jinit_0 o) o))

    
(defn jm_set_0 [this]
  (let [ l_initInfoEntity (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_initInfoEntity (InitInfoEntity/jnew_0))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                    (do
                    (JR/scall 'PreLogUtil :jm_put_3 "created entity" "InitInfo" "set()")))
                (if (not (JR/invoke @l_initInfoEntity :jm_is_0))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                        (do
                        (JR/scall 'PreLogUtil :jm_put_3 "adding" "InitInfo" "set()")))
                    (JR/invoke @l_initInfoEntity :jm_add_0))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                        (do
                        (JR/scall 'PreLogUtil :jm_put_3 "update" "InitInfo" "set()")))
                    (JR/invoke @l_initInfoEntity :jm_update_0)))
                (JR/fset this :hasRead false))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                    (do
                    (JR/scall 'PreLogUtil :jm_putOE_4 "error" "InitInfo" "set()" @l_e)))) :else (throw jt))))))))

    
(defn jm_set_1 [this p_hashMap]
  (let [ l_hashMap p_hashMap l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/fset this :testing (JR/invoke l_hashMap :jm_get_1 (JR/fget this :TESTING)))
                (JR/fset this :mainPath (AbPath/jnew_2 (JR/invoke l_hashMap :jm_get_1 (JR/fget this :MAINPATH)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
                (JR/fset this :testHtmlPath (AbPath/jnew_2 (JR/invoke l_hashMap :jm_get_1 (JR/fget this :TESTHTMLPATH)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                    (do
                    (JR/scall 'PreLogUtil :jm_putOE_4 "error" "InitInfo" "set()" @l_e)))) :else (throw jt))))))))
(JR/signature 'InitInfo :jm_set_1 "Ljava/util/HashMap;" 'jm_set_1)

    
(defn jm_get_0 [this]
  (let [ l_initInfoEntity (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/fset this :testing nil)
                (JR/fset this :mainPath nil)
                (JR/fset this :testHtmlPath nil)
                (vreset! l_initInfoEntity (InitInfoEntity/jnew_0))
                (JR/invoke @l_initInfoEntity :jm_get_0))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                    (do
                    (JR/scall 'PreLogUtil :jm_putOE_4 "error" "InitInfo" "set()" @l_e)))
                (JR/jreturn)) :else (throw jt)))))))))

    
(defn jm_setHasRead_1 [this p_value]
  (let [ l_value p_value]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :hasRead l_value))))
(JR/signature 'InitInfo :jm_setHasRead_1 "Z" 'jm_setHasRead_1)

    
(defn jm_updateIfNeeded_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (if (not (JR/fget this :hasRead))
                    (do
                    (JR/fset this :hasRead true)
                    (InitInfo/jm_get_0 this))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                    (do
                    (JR/scall 'PreLogUtil :jm_putOE_4 "error" "InitInfo" "updateIfNeeded()" @l_e)))
                (JR/jreturn)) :else (throw jt)))))))))

    
(defn jm_isTesting_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (InitInfo/jm_updateIfNeeded_0 this)
            (JR/jreturn (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_getFromString_1 (JR/fget this :testing))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 "error" "InitInfo" "updateIfNeeded()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_getTesting_0 [this]
  (let []
        (InitInfo/jm_updateIfNeeded_0 this)
        (JR/fget this :testing)))

    
(defn jm_getTestHtmlPath_0 [this]
  (let []
        (InitInfo/jm_updateIfNeeded_0 this)
        (if (some? (JR/fget this :testHtmlPath))
            (do
            (JR/to-string-of (JR/fget this :testHtmlPath)))
            (do
            nil))))

    
(defn jm_getMainPath_0 [this]
  (let []
        (InitInfo/jm_updateIfNeeded_0 this)
        (if (some? (JR/fget this :mainPath))
            (do
            (JR/to-string-of (JR/fget this :mainPath)))
            (do
            nil))))

    
(defn jm_setTesting_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :testing l_value)))
(JR/signature 'InitInfo :jm_setTesting_1 "Ljava/lang/String;" 'jm_setTesting_1)

    
(defn jm_setTestHtmlPath_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :testHtmlPath l_value)))
(JR/signature 'InitInfo :jm_setTestHtmlPath_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_setTestHtmlPath_1)

    
(defn jm_setMainPath_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :mainPath l_value)))
(JR/signature 'InitInfo :jm_setMainPath_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_setMainPath_1)

    
(defn jm_isMainPathValid_1 [this p_abPath]
  (let [ l_abPath p_abPath]
        true))
(JR/signature 'InitInfo :jm_isMainPathValid_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_isMainPathValid_1)

    
(defn jm_isTestHtmlPathValid_1 [this p_abPath]
  (let [ l_abPath p_abPath]
        true))
(JR/signature 'InitInfo :jm_isTestHtmlPathValid_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_isTestHtmlPathValid_1)

    
(defn jm_isTestingValid_1 [this p_testing]
  (let [ l_testing p_testing]
        (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_isStringBoolean_1 l_testing)))
(JR/signature 'InitInfo :jm_isTestingValid_1 "Ljava/lang/String;" 'jm_isTestingValid_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget this :TESTING) (JR/invoke this :jm_getTesting_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget this :MAINPATH) (JR/invoke this :jm_getMainPath_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget this :TESTHTMLPATH) (JR/invoke this :jm_getTestHtmlPath_0))
        @l_hashMap))



