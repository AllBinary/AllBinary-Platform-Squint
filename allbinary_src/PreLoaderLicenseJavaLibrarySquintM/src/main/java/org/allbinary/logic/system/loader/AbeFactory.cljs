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
;; package org.allbinary.logic.system.loader

(ns AbeFactory (:require-macros [JR]))

(JR/register 'AbeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :useCustomLoader false)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :useCustomLoader false)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbeFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbeFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_abeClientInformation p_className]
  (let [ l_abeClientInformation p_abeClientInformation l_className p_className l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/jreturn (JR/invoke (JR/invoke this :jm_getClass_2 l_abeClientInformation l_className) :jm_newInstance_0)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Failure for: ") (JR/s l_className)) this "getInstance(classname)" @l_e)))
                (JR/jthrow @l_e))
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Failure for: ") (JR/s l_className)) this "getInstance(classname)" @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'AbeFactory :jm_getInstance_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;" 'jm_getInstance_2)

    
(defn jm_getInstance_4 [this p_abeClientInformation p_className p_classes p_params]
  (let [ l_abeClientInformation p_abeClientInformation l_className p_className l_classes p_classes l_params p_params l_constructor (volatile! nil) l_parent (volatile! nil) l_myClass (volatile! nil) l_loader (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_constructor nil)
            (try (do
                (vreset! l_parent (JR/scall 'WebappClassLoaderInfo :jm_getLoader_0))
                (if (JR/fget this :useCustomLoader)
                    (do
                    (vreset! l_loader (AbeClassLoader/jnew_2 @l_parent (JR/invoke (JR/scall 'AbKeys :jm_getInstance_0) :jm_getKey_2 l_abeClientInformation l_className)))
                    (vreset! l_myClass (JR/invoke @l_loader :jm_loadClass_1 l_className))
                    (vreset! l_constructor (JR/invoke @l_myClass :jm_getConstructor_1 l_classes))
                    (JR/jreturn (JR/invoke @l_constructor :jm_newInstance_1 l_params)))
                    (do
                    (vreset! l_myClass (JR/invoke @l_parent :jm_loadClass_1 l_className))
                    (vreset! l_constructor (JR/invoke @l_myClass :jm_getConstructor_1 l_classes))
                    (JR/jreturn (JR/invoke @l_constructor :jm_newInstance_1 l_params)))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Failure for: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 l_className)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'ConstructorUtil :jm_view_2 @l_constructor (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE)))
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) this "getInstance(className,params)" @l_e)))
                (JR/jthrow @l_e))
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Failure for: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 l_className)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'ConstructorUtil :jm_view_2 @l_constructor (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE)))
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) this "getInstance(className,params)" @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'AbeFactory :jm_getInstance_4 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;" 'jm_getInstance_4)

    
(defn jm_getClass_2 [this p_abeClientInformation p_className]
  (let [ l_abeClientInformation p_abeClientInformation l_className p_className l_parent (volatile! nil) l_c (volatile! nil) l_loader (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_parent (JR/scall 'WebappClassLoaderInfo :jm_getLoader_0))
                (if (JR/fget this :useCustomLoader)
                    (do
                    (vreset! l_loader (AbeClassLoader/jnew_2 @l_parent (JR/invoke (JR/scall 'AbKeys :jm_getInstance_0) :jm_getKey_2 l_abeClientInformation l_className)))
                    (vreset! l_c (JR/invoke @l_loader :jm_loadClass_1 l_className))
                    (JR/jreturn @l_c))
                    (do
                    (vreset! l_c (JR/invoke @l_parent :jm_loadClass_1 l_className))
                    (JR/jreturn @l_c))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Failure for: ") (JR/s l_className)) this "getClass(className)" @l_e)))
                (JR/jthrow @l_e))
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Failure for: ") (JR/s l_className)) this "getClass(className)" @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'AbeFactory :jm_getClass_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;" 'jm_getClass_2)



