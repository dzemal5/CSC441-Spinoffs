ALTER TABLE public.titles ENABLE ROW LEVEL SECURITY;
GRANT SELECT ON public.titles TO anon;
CREATE POLICY "Public can read titles" ON public.titles
FOR select TO anon USING (true);
