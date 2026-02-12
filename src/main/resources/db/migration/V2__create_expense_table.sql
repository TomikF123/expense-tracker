CREATE TABLE EXPENSES(
                      id UUID PRIMARY KEY DEFAULT gen_random_uuid() NOT NULL,
                      amount FLOAT,
                      description VARCHAR

                    )