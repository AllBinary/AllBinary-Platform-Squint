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
;; package org.allbinary.logic.system.security.licensing

(ns LicenseClientAndServerTest (:require-macros [JR]))

(JR/register 'LicenseClientAndServerTest nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :vector nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :vector (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_1 [this p_options]
  (let [ l_options p_options l_index (volatile! nil) l_file (volatile! nil) l_reader (volatile! nil) l_lineNumberReader (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_setFilePath_1 (str (JR/s (JR/sget 'PrintLicenseInitInfo "PATH")) (JR/s (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH))))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index (JR/alen l_options)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke (JR/fget this :vector) :jm_add_1 (JR/aget* l_options @l_index))))
        (if (< (JR/alen l_options) 2)
            (do
            (vreset! l_file (JR/jvm-new java.io.File (str (JR/s (JR/sget 'PrintLicenseInitInfo "PATH")) (JR/s "testlicenseservers.txt"))))
            (vreset! l_reader (JR/jvm-new java.io.FileReader @l_file))
            (vreset! l_lineNumberReader (JR/jvm-new java.io.LineNumberReader @l_reader))
            (JR/jwhile false false (JR/invoke @l_lineNumberReader :jm_ready_0)
                (JR/invoke (JR/fget this :vector) :jm_add_1 (JR/invoke @l_lineNumberReader :jm_readLine_0))))))
  this)

(defn jnew_1 [p_options ]
  (let [o (JR/alloc 'LicenseClientAndServerTest)] (jinit_1 o p_options) o))

    
(defn jm_test_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_list (volatile! nil) l_TESTING (volatile! nil) l_PROCESSING (volatile! nil) l_END (volatile! nil) l_RESULT (volatile! nil) l_size (volatile! nil) l_serverName (volatile! nil) l_licenseInitInfo (volatile! nil) l_abeClientInformation (volatile! nil) l_xmlRpcAbeLicenseClient (volatile! nil) l_abeLicenseInterface (volatile! nil) l_e (volatile! nil) l_index (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (try (do
                (vreset! l_list (BasicArrayListD/jnew_0))
                (vreset! l_TESTING "Testing with new licence:<br/>")
                (vreset! l_PROCESSING "Processing: <br/>")
                (vreset! l_END "<br/>End<br/>")
                (vreset! l_RESULT "Test Result: ")
                (vreset! l_size (JR/invoke (JR/fget this :vector) :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_TESTING)
                    (vreset! l_serverName (JR/invoke (JR/fget this :vector) :jm_get_1 @l_index))
                    (try (do
                        (vreset! l_licenseInitInfo (LicenseInitInfo/jnew_0))
                        (JR/invoke @l_licenseInitInfo :jm_addServer_1 @l_serverName)
                        (JR/invoke (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0) :jm_write_1 @l_licenseInitInfo)
                        (vreset! l_abeClientInformation (JR/scall 'AbeClientInformationInterfaceFactory :jm_getInstance_0))
                        (vreset! l_xmlRpcAbeLicenseClient (XmlRpcAbeLicenseRetrievalClient/jnew_1 @l_abeClientInformation))
                        (vreset! l_abeLicenseInterface (JR/invoke @l_xmlRpcAbeLicenseClient :jm_get_1 nil))
                        (if (some? @l_abeLicenseInterface)
                            (do
                            (JR/invoke @l_stringBuffer :jm_append_1 @l_PROCESSING)
                            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_abeLicenseInterface))))
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_END)
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s @l_RESULT) (JR/s (JR/to-string-of @l_stringBuffer))) this "test")
                        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0)))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                        (JR/invoke @l_list :jm_add_1 @l_serverName)
                        (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Test Error: ") (JR/s (JR/to-string-of @l_stringBuffer))) this "test" @l_e)) :else (throw jt)))))))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Total Servers Failed: ") (JR/s (JR/invoke @l_list :jm_size_0)))) (JR/s " Failed Servers: "))) (JR/s (JR/to-string-of @l_list))) this "test"))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Test Error: ") (JR/s (JR/to-string-of @l_stringBuffer))) this "test" @l_e)) :else (throw jt))))))))

    
(defn jm_main_1 [p_args]
  (let [this nil l_args p_args l_licensingTest (volatile! nil) l_logUtil (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_licensingTest (LicenseClientAndServerTest/jnew_1 l_args))
            (JR/invoke @l_licensingTest :jm_test_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :EXCEPTION) "main()" "main()" @l_e)) :else (throw jt)))))))



