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

(ns AbeClassLoader (:require-macros [JR]))

(JR/register 'AbeClassLoader 'java.lang.ClassLoader '[])

(def jsv_classes (atom nil))
(def jsv_PATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_classes [] (JR/ensure-init jclinit-state jclinit) @jsv_classes)
(defn jstatic_set_classes [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_classes v))
(defn jstatic_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_PATH)
(defn jstatic_set_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_classes (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abCryptUtil nil)
  (JR/fdefault this :LOAD_CLASS nil)
  (JR/fdefault this :ENCRYPTED_EXTENSION nil)
  (JR/fdefault this :key nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abCryptUtil (JR/scall 'AbCryptUtil :jm_getInstance_0))
    (JR/fset this :LOAD_CLASS "loadClass")
    (JR/fset this :ENCRYPTED_EXTENSION (str (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)) (JR/s "abc")))
  this)

    
(defn jinit_2 [this p_parent p_key]
  (let [ l_parent p_parent l_key p_key]
        (JR/jsuper-init this 'java.lang.ClassLoader [l_parent]) (jinitfields this)
        (JR/fset this :key l_key)
        (AbeClassLoader/jstatic_set_PATH (str (JR/s (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) (JR/s "WEB-INF/classes/"))))
  this)

(defn jnew_2 [p_parent p_key ]
  (let [o (JR/alloc 'AbeClassLoader)] (jinit_2 o p_parent p_key) o))

    
(defn jm_findLoadedClass1_1 [this p_name]
  (let [ l_name p_name]
        (JR/invoke (AbeClassLoader/jstatic_classes) :jm_get_1 l_name)))
(JR/signature 'AbeClassLoader :jm_findLoadedClass1_1 "Ljava/lang/String;" 'jm_findLoadedClass1_1)

    
(defn jm_loadClass_1 [this p_name]
  (let [ l_name p_name](JR/method
        (JR/locking this
            (JR/jreturn (JR/invoke this :jm_loadClass_2 l_name false))))))
(JR/signature 'AbeClassLoader :jm_loadClass_1 "Ljava/lang/String;" 'jm_loadClass_1)

    
(defn jm_loadClass_2 [this p_name p_resolve]
  (let [ l_name p_name l_resolve p_resolve l_loadedWith (volatile! nil) l_logBuffer (volatile! nil) l_myClass (volatile! nil) l_normalClass (volatile! nil) l_e (volatile! nil) l_classBytes (volatile! nil)](JR/method
        (JR/locking this
            (vreset! l_loadedWith "findLoadedClass1")
            (vreset! l_logBuffer (LogBuffer/jnew_0))
            (try (do
                (vreset! l_myClass (JR/invoke this :jm_findLoadedClass1_1 l_name))
                (if (nil? @l_myClass)
                    (do
                    (try (do
                        (vreset! l_loadedWith "super.loadClass")
                        (vreset! l_normalClass (JR/invoke-super java.lang.ClassLoader this :jm_loadClass_2 l_name l_resolve))
                        (if (some? @l_normalClass)
                            (do
                            (JR/jreturn @l_normalClass))))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.ClassNotFoundException) (do (vreset! l_e je)
                        (JR/invoke @l_logBuffer :jm_add_1 (JR/scall 'LogFactory :jm_getInstance_4 (str (JR/s (str (JR/s (str (JR/s "Failed to Load Class: ") (JR/s l_name))) (JR/s "\nwith: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS) @l_e)))
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        (JR/invoke @l_logBuffer :jm_add_1 (JR/scall 'LogFactory :jm_getInstance_4 (str (JR/s (str (JR/s (str (JR/s "Failed to Load Class: ") (JR/s l_name))) (JR/s "\nwith: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS) @l_e)))
                            (JR/instance-of je java.lang.NoClassDefFoundError) (do (vreset! l_e je)
                        (JR/invoke @l_logBuffer :jm_add_1 (JR/scall 'LogFactory :jm_getInstanceF_3 (str (JR/s (str (JR/s (str (JR/s "NoClassDefFoundError Failed Loaded Class: ") (JR/s l_name))) (JR/s "\nwith: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS)))) :else (throw jt)))))
                    (vreset! l_classBytes (AbeClassLoader/jm_loadClassBytesFromFile_1 this l_name))
                    (if (nil? @l_classBytes)
                        (do
                        (JR/jthrow (JR/jvm-new java.lang.ClassNotFoundException (str (JR/s (str (JR/s (str (JR/s "My Bytes not loaded for: ") (JR/s l_name))) (JR/s "\nwith: "))) (JR/s "loadClassBytes"))))))
                    (vreset! l_myClass (JR/invoke this :jm_defineClass_4 l_name @l_classBytes 0 (JR/alen @l_classBytes)))
                    (if (nil? @l_myClass)
                        (do
                        (JR/jthrow (JR/jvm-new java.lang.ClassNotFoundException (str (JR/s (str (JR/s (str (JR/s "My Class Not Defineable for: ") (JR/s l_name))) (JR/s "\nwith: "))) (JR/s "loadClassBytes"))))))
                    (JR/invoke (AbeClassLoader/jstatic_classes) :jm_put_2 l_name @l_myClass))
                    (do
                    (JR/invoke @l_logBuffer :jm_add_1 (JR/scall 'LogFactory :jm_getInstanceF_3 (str (JR/s (str (JR/s (str (JR/s "Already Loaded: ") (JR/s l_name))) (JR/s "\nwith: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS)))))
                (JR/invoke this :jm_resolveClass_1 @l_myClass)
                (JR/jreturn @l_myClass))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (JR/invoke @l_logBuffer :jm_logAll_0)
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (str (JR/s (str (JR/s "Failure loading: ") (JR/s l_name))) (JR/s "\nwith: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'AbeClassLoader :jm_loadClass_2 "Ljava/lang/String;Z" 'jm_loadClass_2)

    
(defn jm_loadClassBytesFromFile_1 [this p_name]
  (let [ l_name p_name l_in (volatile! nil) l_cname (volatile! nil) l_decrypted (volatile! nil) l_e (volatile! nil) l_loadedWith (volatile! nil)](JR/method
        (vreset! l_in nil)
        (vreset! l_cname (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (try (do
            (vreset! l_cname (str (JR/s (str (JR/s (AbeClassLoader/jstatic_PATH)) (JR/s (JR/invoke l_name :jm_replace_2 \. (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATORCHAR))))) (JR/s (JR/fget this :ENCRYPTED_EXTENSION))))
            (vreset! l_in (JR/jvm-new java.io.FileInputStream @l_cname))
            (vreset! l_decrypted (JR/invoke (JR/fget this :abCryptUtil) :jm_decrypt_2 @l_in (JR/fget this :key)))
            (JR/jreturn @l_decrypted))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.io.IOException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (str (JR/s (str (JR/s "(Before LogBuffer Output) Failure loading Encrypted: ") (JR/s l_name))) (JR/s " File: "))) (JR/s @l_cname)) "AbeClassLoader" "loadClassBytes" @l_e)))
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_in))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_loadedWith "loadClassBytes")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "(Before LogBuffer Output) Failed to Loaded Class: ") (JR/s l_name))) (JR/s " File: "))) (JR/s @l_cname))) (JR/s "\nwith: "))) (JR/s @l_loadedWith)) this "loadClassBytes" @l_e))))
                (JR/instance-of je java.lang.NoClassDefFoundError) (do (vreset! l_e je)
            (vreset! l_loadedWith "loadClassBytes")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "(Before LogBuffer Output) NoClassDefFoundError Failed Loaded Class: ") (JR/s l_name))) (JR/s " File: "))) (JR/s @l_cname))) (JR/s "\nwith: "))) (JR/s @l_loadedWith)) this "loadClassBytes")))) :else (throw jt)))))
        nil)))
(JR/signature 'AbeClassLoader :jm_loadClassBytesFromFile_1 "Ljava/lang/String;" 'jm_loadClassBytesFromFile_1)

    
(defn jm_oldLoadClass_2 [this p_name p_resolve]
  (let [ l_name p_name l_resolve p_resolve l_loadedWith (volatile! nil) l_myClass (volatile! nil) l_normalClass (volatile! nil) l_e (volatile! nil) l_classBytes (volatile! nil)](JR/method
        (JR/locking this
            (vreset! l_loadedWith "findLoadedClass1")
            (try (do
                (vreset! l_myClass (JR/invoke this :jm_findLoadedClass1_1 l_name))
                (if (nil? @l_myClass)
                    (do
                    (try (do
                        (vreset! l_loadedWith "super.loadClass")
                        (vreset! l_normalClass (JR/invoke-super java.lang.ClassLoader this :jm_loadClass_2 l_name l_resolve))
                        (if (some? @l_normalClass)
                            (do
                            (JR/jreturn @l_normalClass))))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.ClassNotFoundException) (do (vreset! l_e je)
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADER))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Failed Loaded Class: ") (JR/s l_name))) (JR/s " with: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS)))))
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADER))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Failed Loaded Class: ") (JR/s l_name))) (JR/s " with: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS)))))
                            (JR/instance-of je java.lang.NoClassDefFoundError) (do (vreset! l_e je)
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADER))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Failed Loaded Class: ") (JR/s l_name))) (JR/s " with: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS))))) :else (throw jt)))))
                    (vreset! l_loadedWith "loadClassBytes")
                    (vreset! l_classBytes (AbeClassLoader/jm_loadClassBytesFromFile_1 this l_name))
                    (if (nil? @l_classBytes)
                        (do
                        (JR/jthrow (JR/jvm-new java.lang.ClassNotFoundException (str (JR/s "Bytes not loaded for: ") (JR/s l_name))))))
                    (vreset! l_myClass (JR/invoke this :jm_defineClass_4 l_name @l_classBytes 0 (JR/alen @l_classBytes)))
                    (if (nil? @l_myClass)
                        (do
                        (JR/jthrow (JR/jvm-new java.lang.ClassNotFoundException (str (JR/s "Class Not Defineable for: ") (JR/s l_name))))))
                    (JR/invoke (AbeClassLoader/jstatic_classes) :jm_put_2 l_name @l_myClass))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADER))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Already Loaded: ") (JR/s l_name))) (JR/s " with: "))) (JR/s @l_loadedWith)) this (JR/fget this :LOAD_CLASS))))))
                (JR/invoke this :jm_resolveClass_1 @l_myClass)
                (JR/jreturn @l_myClass))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LOADERERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Failure loading: ") (JR/s l_name)) "AbeClassLoader" (JR/fget this :LOAD_CLASS) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'AbeClassLoader :jm_oldLoadClass_2 "Ljava/lang/String;Z" 'jm_oldLoadClass_2)



